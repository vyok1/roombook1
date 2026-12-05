package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class roomcontroller {

    @GetMapping("/room")
    public String book(
            @RequestParam String name,
            @RequestParam String typ,
            @RequestParam int days) {
        return "Welcome to our hotel, " + name + "! Room type: " + typ + " for " + days + " days.";
    }
}

