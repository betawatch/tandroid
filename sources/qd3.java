// default package

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qd3 extends a84 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final qd3 w;
    public static final long x;

    static {
        Long l;
        qd3 qd3Var = new qd3();
        w = qd3Var;
        qd3Var.h(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        x = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // a84, og3
    public final hs3 a(long j, p5c p5cVar, a03 a03Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return ew7.a;
        }
        long nanoTime = System.nanoTime();
        x74 x74Var = new x74(j2 + nanoTime, p5cVar);
        q(nanoTime, x74Var);
        return x74Var;
    }

    @Override // a84
    public final void k(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.k(runnable);
    }

    @Override // a84
    public final Thread n() {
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

    @Override // a84
    public final void p(long j, y74 y74Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void r() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(this, a84.r, (Object) null);
            unsafe.putObjectVolatile(this, a84.h, (Object) null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean o;
        y3c.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    r();
                    if (o()) {
                    }
                } else {
                    debugStatus = 1;
                    notifyAll();
                    long j = Long.MAX_VALUE;
                    while (true) {
                        Thread.interrupted();
                        long i2 = i();
                        if (i2 == Long.MAX_VALUE) {
                            long nanoTime = System.nanoTime();
                            if (j == Long.MAX_VALUE) {
                                j = x + nanoTime;
                            }
                            long j2 = j - nanoTime;
                            if (j2 <= 0) {
                                _thread = null;
                                r();
                                if (o()) {
                                    return;
                                }
                            } else if (i2 > j2) {
                                i2 = j2;
                            }
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        if (i2 > 0) {
                            int i3 = debugStatus;
                            if (!(i3 == 2 || i3 == 3)) {
                                LockSupport.parkNanos(this, i2);
                            } else if (o) {
                                return;
                            }
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            r();
            if (!o()) {
                n();
            }
        }
    }

    @Override // a84, v74
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // d03
    public final String toString() {
        return "DefaultExecutor";
    }
}
