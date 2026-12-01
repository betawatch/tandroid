// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class l64 extends g64 implements cf3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = dx.a;
        r = unsafe.objectFieldOffset(l64.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(l64.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(l64.class.getDeclaredField("_isCompleted$volatile"));
    }

    public lq3 a(long j, qxb qxbVar, qy2 qy2Var) {
        return hc3.a.a(j, qxbVar, qy2Var);
    }

    @Override // cf3
    public final void b(long j, jb1 jb1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            h64 h64Var = new h64(this, j2 + nanoTime, jb1Var);
            p(nanoTime, h64Var);
            jb1Var.v(new eb1(h64Var, (byte) 2));
        }
    }

    @Override // ty2
    public final void c(qy2 qy2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // g64
    public final long h() {
        Unsafe unsafe;
        l64 l64Var;
        Unsafe unsafe2;
        Runnable runnable;
        j64 j64Var;
        yd3 yd3Var = kjd.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = dx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof fh6)) {
                        l64Var = this;
                        if (objectVolatile == yd3Var) {
                            break;
                        }
                        do {
                            unsafe2 = dx.a;
                            if (unsafe2.compareAndSwapObject(l64Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(l64Var, j) == objectVolatile);
                        this = l64Var;
                    } else {
                        fh6 fh6Var = (fh6) objectVolatile;
                        Object d = fh6Var.d();
                        if (d != fh6.e) {
                            Runnable runnable2 = (Runnable) d;
                            l64Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        fh6 c = fh6Var.c();
                        while (true) {
                            Unsafe unsafe3 = dx.a;
                            l64Var = this;
                            if (!unsafe3.compareAndSwapObject(l64Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(l64Var, j) == objectVolatile) {
                                this = l64Var;
                            }
                        }
                        this = l64Var;
                    }
                } else {
                    l64Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            js jsVar = l64Var.e;
            if (((jsVar == null || jsVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(l64Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof fh6) {
                        long longVolatile = unsafe2.getLongVolatile((fh6) objectVolatile2, fh6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == yd3Var) {
                        return Long.MAX_VALUE;
                    }
                }
                k64 k64Var = (k64) unsafe.getObjectVolatile(l64Var, h);
                if (k64Var != null) {
                    synchronized (k64Var) {
                        j64[] j64VarArr = k64Var.a;
                        j64Var = j64VarArr != null ? j64VarArr[0] : null;
                    }
                    if (j64Var != null) {
                        long nanoTime = j64Var.a - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void j(Runnable runnable) {
        k();
        if (!l(runnable)) {
            gc3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        j64 j64Var;
        k64 k64Var = (k64) dx.a.getObjectVolatile(this, h);
        if (k64Var == null || k64Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (k64Var) {
                j64[] j64VarArr = k64Var.a;
                j64 j64Var2 = j64VarArr != null ? j64VarArr[0] : null;
                if (j64Var2 != null) {
                    j64Var = ((nanoTime - j64Var2.a) > 0L ? 1 : ((nanoTime - j64Var2.a) == 0L ? 0 : -1)) >= 0 ? l(j64Var2) : false ? k64Var.d(0) : null;
                }
            }
        } while (j64Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        l64 l64Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = dx.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = dx.a;
                    l64 l64Var2 = this;
                    runnable2 = runnable;
                    l64Var = l64Var2;
                    if (unsafe4.compareAndSwapObject(l64Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(l64Var, j) == null) {
                        this = l64Var;
                        runnable = runnable2;
                    }
                }
                this = l64Var;
                runnable = runnable2;
            } else {
                l64Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof fh6) {
                    fh6 fh6Var = (fh6) objectVolatile;
                    int a = fh6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        fh6 c = fh6Var.c();
                        do {
                            unsafe2 = dx.a;
                            if (!unsafe2.compareAndSwapObject(l64Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(l64Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = l64Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == kjd.b) {
                        break;
                    }
                    fh6 fh6Var2 = new fh6(8, true);
                    fh6Var2.a((Runnable) objectVolatile);
                    fh6Var2.a(runnable2);
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(l64Var, r, objectVolatile, fh6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(l64Var, j) == objectVolatile);
                    this = l64Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread m();

    public final boolean n() {
        js jsVar = this.e;
        if (jsVar != null ? jsVar.isEmpty() : true) {
            Unsafe unsafe = dx.a;
            k64 k64Var = (k64) unsafe.getObjectVolatile(this, h);
            if (k64Var != null && k64Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof fh6) {
                    long longVolatile = unsafe.getLongVolatile((fh6) objectVolatile, fh6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == kjd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, j64 j64Var) {
        gc3.w.p(j, j64Var);
    }

    public final void p(long j, j64 j64Var) {
        l64 l64Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = dx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            l64Var = this;
            c = 1;
        } else {
            k64 k64Var = (k64) unsafe2.getObjectVolatile(this, j2);
            if (k64Var == null) {
                k64 k64Var2 = new k64();
                k64Var2.c = j;
                while (true) {
                    unsafe = dx.a;
                    l64Var = this;
                    if (unsafe.compareAndSwapObject(l64Var, h, (Object) null, k64Var2) || unsafe.getObjectVolatile(l64Var, j2) != null) {
                        break;
                    } else {
                        this = l64Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(l64Var, j2);
                objectVolatile.getClass();
                k64Var = (k64) objectVolatile;
                unsafe2 = unsafe;
            } else {
                l64Var = this;
            }
            c = j64Var.c(j, k64Var, l64Var);
        }
        if (c != 0) {
            if (c == 1) {
                l64Var.o(j, j64Var);
                return;
            } else {
                if (c != 2) {
                    qmb.g("unexpected result");
                    return;
                }
                return;
            }
        }
        k64 k64Var3 = (k64) unsafe2.getObjectVolatile(l64Var, j2);
        if (k64Var3 != null) {
            synchronized (k64Var3) {
                j64[] j64VarArr = k64Var3.a;
                r12 = j64VarArr != null ? j64VarArr[0] : null;
            }
        }
        if (r12 != j64Var || Thread.currentThread() == (m = l64Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // g64
    public void shutdown() {
        yd3 yd3Var;
        Unsafe unsafe;
        j64 d;
        fwb.a.set(null);
        dx.a.putIntVolatile(this, n, 1);
        yd3 yd3Var2 = kjd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = dx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                yd3Var = yd3Var2;
                if (!(objectVolatile instanceof fh6)) {
                    if (objectVolatile == yd3Var) {
                        break;
                    }
                    fh6 fh6Var = new fh6(8, true);
                    fh6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, fh6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    yd3Var2 = yd3Var;
                } else {
                    ((fh6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    yd3Var = yd3Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, yd3Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        yd3Var2 = yd3Var;
                    }
                }
                yd3Var2 = yd3Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            k64 k64Var = (k64) dx.a.getObjectVolatile(this, h);
            if (k64Var == null) {
                return;
            }
            synchronized (k64Var) {
                d = k64Var.b() > 0 ? k64Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
