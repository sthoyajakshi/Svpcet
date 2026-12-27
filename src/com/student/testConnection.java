package com.student;
import java.sql.Connection;
public class testConnection {
	public static void main(String [] args) {
		Connection con = DBConnection.getConnection();
		if (con != null) {
			System.out.println("JDBC Connection Sucessful");
		} else {
			System.out.println("Connection Failed!");
		}
	}

}
