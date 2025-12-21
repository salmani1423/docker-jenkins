package com.fintech.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

	
	@GetMapping("/test")
	public String testDockerJenkins() {
		
	System.out.println("welcome to Spring Boot + Docker");
		
		return "program is running........";
	}
}
