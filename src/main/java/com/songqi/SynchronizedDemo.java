package com.songqi;

/**
 * Date:2025/3/2
 * Author：songqi
 * Description:
 */

public class SynchronizedDemo {
    public void method() {
        synchronized (this) {
            System.out.println("synchronized 代码块");
        }
    }
}
