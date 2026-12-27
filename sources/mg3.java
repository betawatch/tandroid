// default package

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mg3 extends zb4 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final mg3 w;
    public static final long x;

    static {
        Long l;
        mg3 mg3Var = new mg3();
        w = mg3Var;
        mg3Var.j(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        x = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // zb4, bk3
    public final uv3 a(long j, rwd rwdVar, c23 c23Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return k28.a;
        }
        long nanoTime = System.nanoTime();
        wb4 wb4Var = new wb4(j2 + nanoTime, rwdVar);
        t(nanoTime, wb4Var);
        return wb4Var;
    }

    @Override // zb4
    public final void n(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.n(runnable);
    }

    @Override // zb4
    public final Thread q() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(w.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean r;
        zud.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    u();
                    if (r()) {
                    }
                } else {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long l = l();
                        if (l == Long.MAX_VALUE) {
                            long nanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = x + nanoTime;
                            }
                            long j2 = j - nanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                u();
                                if (r()) {
                                    return;
                                }
                            } else if (l > j2) {
                                l = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (l > 0) {
                            int i2 = debugStatus;
                            if (!(i2 == 2 || i2 == 3)) {
                                LockSupport.parkNanos(this, l);
                            } else if (r) {
                                return;
                            }
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            u();
            if (!r()) {
                q();
            }
        }
    }

    @Override // zb4
    public final void s(long j, xb4 xb4Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // zb4, ub4
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // f23
    public final String toString() {
        return "DefaultExecutor";
    }

    public final synchronized void u() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = cz.a;
            unsafe.putObjectVolatile(this, zb4.r, (Object) null);
            unsafe.putObjectVolatile(this, zb4.h, (Object) null);
            notifyAll();
        }
    }
}
