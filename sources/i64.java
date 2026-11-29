// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class i64 extends d64 implements ff3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = fy.a;
        r = unsafe.objectFieldOffset(i64.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(i64.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(i64.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // ff3
    public lq3 a(long j, pvb pvbVar, sy2 sy2Var) {
        return jc3.a.a(j, pvbVar, sy2Var);
    }

    @Override // ff3
    public final void b(long j, xb1 xb1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            e64 e64Var = new e64(this, j2 + nanoTime, xb1Var);
            p(nanoTime, e64Var);
            xb1Var.v(new sb1(e64Var, (byte) 2));
        }
    }

    @Override // vy2
    public final void c(sy2 sy2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // d64
    public final long h() {
        Unsafe unsafe;
        i64 i64Var;
        Unsafe unsafe2;
        Runnable runnable;
        g64 g64Var;
        ky5 ky5Var = bhd.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = fy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof xf6)) {
                        i64Var = this;
                        if (objectVolatile == ky5Var) {
                            break;
                        }
                        do {
                            unsafe2 = fy.a;
                            if (unsafe2.compareAndSwapObject(i64Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(i64Var, j) == objectVolatile);
                        this = i64Var;
                    } else {
                        xf6 xf6Var = (xf6) objectVolatile;
                        Object d = xf6Var.d();
                        if (d != xf6.e) {
                            Runnable runnable2 = (Runnable) d;
                            i64Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        xf6 c = xf6Var.c();
                        while (true) {
                            Unsafe unsafe3 = fy.a;
                            i64Var = this;
                            if (!unsafe3.compareAndSwapObject(i64Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(i64Var, j) == objectVolatile) {
                                this = i64Var;
                            }
                        }
                        this = i64Var;
                    }
                } else {
                    i64Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            lt ltVar = i64Var.e;
            if (((ltVar == null || ltVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(i64Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof xf6) {
                        long longVolatile = unsafe2.getLongVolatile((xf6) objectVolatile2, xf6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == ky5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                h64 h64Var = (h64) unsafe.getObjectVolatile(i64Var, h);
                if (h64Var != null) {
                    synchronized (h64Var) {
                        g64[] g64VarArr = h64Var.a;
                        g64Var = g64VarArr != null ? g64VarArr[0] : null;
                    }
                    if (g64Var != null) {
                        long nanoTime = g64Var.a - System.nanoTime();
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
            ic3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        g64 g64Var;
        h64 h64Var = (h64) fy.a.getObjectVolatile(this, h);
        if (h64Var == null || h64Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (h64Var) {
                g64[] g64VarArr = h64Var.a;
                g64 g64Var2 = g64VarArr != null ? g64VarArr[0] : null;
                if (g64Var2 != null) {
                    g64Var = ((nanoTime - g64Var2.a) > 0L ? 1 : ((nanoTime - g64Var2.a) == 0L ? 0 : -1)) >= 0 ? l(g64Var2) : false ? h64Var.d(0) : null;
                }
            }
        } while (g64Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        i64 i64Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = fy.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = fy.a;
                    i64 i64Var2 = this;
                    runnable2 = runnable;
                    i64Var = i64Var2;
                    if (unsafe4.compareAndSwapObject(i64Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(i64Var, j) == null) {
                        this = i64Var;
                        runnable = runnable2;
                    }
                }
                this = i64Var;
                runnable = runnable2;
            } else {
                i64Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof xf6) {
                    xf6 xf6Var = (xf6) objectVolatile;
                    int a = xf6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        xf6 c = xf6Var.c();
                        do {
                            unsafe2 = fy.a;
                            if (!unsafe2.compareAndSwapObject(i64Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(i64Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = i64Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == bhd.b) {
                        break;
                    }
                    xf6 xf6Var2 = new xf6(8, true);
                    xf6Var2.a((Runnable) objectVolatile);
                    xf6Var2.a(runnable2);
                    do {
                        unsafe = fy.a;
                        if (unsafe.compareAndSwapObject(i64Var, r, objectVolatile, xf6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(i64Var, j) == objectVolatile);
                    this = i64Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread m();

    public final boolean n() {
        lt ltVar = this.e;
        if (ltVar != null ? ltVar.isEmpty() : true) {
            Unsafe unsafe = fy.a;
            h64 h64Var = (h64) unsafe.getObjectVolatile(this, h);
            if (h64Var != null && h64Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof xf6) {
                    long longVolatile = unsafe.getLongVolatile((xf6) objectVolatile, xf6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == bhd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, g64 g64Var) {
        ic3.w.p(j, g64Var);
    }

    public final void p(long j, g64 g64Var) {
        i64 i64Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = fy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            i64Var = this;
            c = 1;
        } else {
            h64 h64Var = (h64) unsafe2.getObjectVolatile(this, j2);
            if (h64Var == null) {
                h64 h64Var2 = new h64();
                h64Var2.c = j;
                while (true) {
                    unsafe = fy.a;
                    i64Var = this;
                    if (unsafe.compareAndSwapObject(i64Var, h, (Object) null, h64Var2) || unsafe.getObjectVolatile(i64Var, j2) != null) {
                        break;
                    } else {
                        this = i64Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(i64Var, j2);
                objectVolatile.getClass();
                h64Var = (h64) objectVolatile;
                unsafe2 = unsafe;
            } else {
                i64Var = this;
            }
            c = g64Var.c(j, h64Var, i64Var);
        }
        if (c != 0) {
            if (c == 1) {
                i64Var.o(j, g64Var);
                return;
            } else {
                if (c != 2) {
                    okb.g("unexpected result");
                    return;
                }
                return;
            }
        }
        h64 h64Var3 = (h64) unsafe2.getObjectVolatile(i64Var, j2);
        if (h64Var3 != null) {
            synchronized (h64Var3) {
                g64[] g64VarArr = h64Var3.a;
                r12 = g64VarArr != null ? g64VarArr[0] : null;
            }
        }
        if (r12 != g64Var || Thread.currentThread() == (m = i64Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // d64
    public void shutdown() {
        ky5 ky5Var;
        Unsafe unsafe;
        g64 d;
        fub.a.set(null);
        fy.a.putIntVolatile(this, n, 1);
        ky5 ky5Var2 = bhd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = fy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                ky5Var = ky5Var2;
                if (!(objectVolatile instanceof xf6)) {
                    if (objectVolatile == ky5Var) {
                        break;
                    }
                    xf6 xf6Var = new xf6(8, true);
                    xf6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = fy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, xf6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    ky5Var2 = ky5Var;
                } else {
                    ((xf6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = fy.a;
                    ky5Var = ky5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, ky5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        ky5Var2 = ky5Var;
                    }
                }
                ky5Var2 = ky5Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            h64 h64Var = (h64) fy.a.getObjectVolatile(this, h);
            if (h64Var == null) {
                return;
            }
            synchronized (h64Var) {
                d = h64Var.b() > 0 ? h64Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
