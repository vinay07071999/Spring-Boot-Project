package net.javaguides.springbootbackend;

import net.javaguides.springbootbackend.model.Employee;
import net.javaguides.springbootbackend.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootBackendApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootBackendApplication.class, args);
	}

	@Autowired
	private EmployeeRepository employeeRepository;


	@Override
	public void run(String... args) throws Exception {
		Employee employee = new Employee();
        employee.setFirstName("Vinay");
		employee.setLastName("Kumar");
		employee.setAddress("Greater Noida");
		employee.setEmailId("kr.vinay1999@gmail.com");
		employeeRepository.save(employee);


		Employee employee1 = new Employee();
		employee1.setFirstName("Monu");
		employee1.setLastName("Kumar");
		employee1.setAddress("Delhi");
		employee1.setEmailId("kr.Monu1999@gmail.com");
		employeeRepository.save(employee1);
	}
}
