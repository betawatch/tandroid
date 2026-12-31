// default package

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bc3 extends k64 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final bc3 w;
    public static final long x;

    static {
        Long l;
        bc3 bc3Var = new bc3();
        w = bc3Var;
        bc3Var.j(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        x = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // k64, qf3
    public final er3 a(long j, rze rzeVar, ux2 ux2Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return ds7.a;
        }
        long nanoTime = System.nanoTime();
        h64 h64Var = new h64(j2 + nanoTime, rzeVar);
        t(nanoTime, h64Var);
        return h64Var;
    }

    @Override // k64
    public final void n(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.n(runnable);
    }

    @Override // k64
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
        yxe.a.set(this);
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

    @Override // k64
    public final void s(long j, i64 i64Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // k64, f64
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // xx2
    public final String toString() {
        return "DefaultExecutor";
    }

    public final synchronized void u() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = jy.a;
            unsafe.putObjectVolatile(this, k64.r, (Object) null);
            unsafe.putObjectVolatile(this, k64.h, (Object) null);
            notifyAll();
        }
    }
}
