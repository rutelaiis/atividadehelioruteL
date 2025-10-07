package com.example.atvrute.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.atvrute.model.User

@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    suspend fun getAll(): List<User>

    @Insert
    suspend fun insert(user: User)
}
