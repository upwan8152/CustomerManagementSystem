package com.example.suppliercrud.controller;

import com.example.suppliercrud.Customer;
import com.example.suppliercrud.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private org.springframework.jdbc.core.JdbcTemplate jdbcTemplate;

    @GetMapping("/customers")
    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    @PostMapping(value = "/customers", consumes = "application/json")
    public Customer add(@RequestBody Customer c) {
        return customerRepository.save(c);
    }

    @PutMapping(value = "/customers/{id}", consumes = "application/json")
    public Customer update(@PathVariable int id, @RequestBody Customer c) {
        return customerRepository.findById(id)
                .map(customer -> {
                    customer.setName(c.getName());
                    customer.setAddress(c.getAddress());
                    return customerRepository.save(customer);
                })
                .orElse(null);
    }

    @DeleteMapping("/customers/{id}")
    public String delete(@PathVariable int id) {
        customerRepository.deleteById(id);
        return "Deleted";
    }

    // Exam Demo Endpoint
    @PostMapping(value = "/sql", consumes = "text/plain")
    public List<Map<String, Object>> executeSql(@RequestBody String sql) {
        return jdbcTemplate.queryForList(sql);
    }
}
