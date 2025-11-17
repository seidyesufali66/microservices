package com.eazybytes.accounts.entity;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "accounts")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Accounts extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "account_number")
    private Long accountNumber;
    @Column(name = "account_type")
    private String accountType;
    @Column(name = "customer_id")
    private Long customerId;
    @Column(name = "branch_address")
    private String branchAddress;



}
