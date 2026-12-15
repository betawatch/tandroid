// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class c84 extends x74 implements rg3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = cy.a;
        r = unsafe.objectFieldOffset(c84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(c84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(c84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // rg3
    public ds3 a(long j, v2c v2cVar, d03 d03Var) {
        return xd3.a.a(j, v2cVar, d03Var);
    }

    @Override // rg3
    public final void b(long j, jc1 jc1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            y74 y74Var = new y74(this, j2 + nanoTime, jc1Var);
            p(nanoTime, y74Var);
            jc1Var.v(new ec1(y74Var, (byte) 2));
        }
    }

    @Override // g03
    public final void c(d03 d03Var, Runnable runnable) {
        j(runnable);
    }

    @Override // x74
    public final long h() {
        Unsafe unsafe;
        c84 c84Var;
        Unsafe unsafe2;
        Runnable runnable;
        a84 a84Var;
        yk9 yk9Var = tod.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof rk6)) {
                        c84Var = this;
                        if (objectVolatile == yk9Var) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(c84Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(c84Var, j) == objectVolatile);
                        this = c84Var;
                    } else {
                        rk6 rk6Var = (rk6) objectVolatile;
                        Object d = rk6Var.d();
                        if (d != rk6.e) {
                            Runnable runnable2 = (Runnable) d;
                            c84Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        rk6 c = rk6Var.c();
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            c84Var = this;
                            if (!unsafe3.compareAndSwapObject(c84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(c84Var, j) == objectVolatile) {
                                this = c84Var;
                            }
                        }
                        this = c84Var;
                    }
                } else {
                    c84Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kt ktVar = c84Var.e;
            if (((ktVar == null || ktVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(c84Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof rk6) {
                        long longVolatile = unsafe2.getLongVolatile((rk6) objectVolatile2, rk6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == yk9Var) {
                        return Long.MAX_VALUE;
                    }
                }
                b84 b84Var = (b84) unsafe.getObjectVolatile(c84Var, h);
                if (b84Var != null) {
                    synchronized (b84Var) {
                        a84[] a84VarArr = b84Var.a;
                        a84Var = a84VarArr != null ? a84VarArr[0] : null;
                    }
                    if (a84Var != null) {
                        long nanoTime = a84Var.a - System.nanoTime();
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
            wd3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        a84 a84Var;
        b84 b84Var = (b84) cy.a.getObjectVolatile(this, h);
        if (b84Var == null || b84Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (b84Var) {
                a84[] a84VarArr = b84Var.a;
                a84 a84Var2 = a84VarArr != null ? a84VarArr[0] : null;
                if (a84Var2 != null) {
                    a84Var = ((nanoTime - a84Var2.a) > 0L ? 1 : ((nanoTime - a84Var2.a) == 0L ? 0 : -1)) >= 0 ? l(a84Var2) : false ? b84Var.d(0) : null;
                }
            }
        } while (a84Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        c84 c84Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = cy.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = cy.a;
                    c84 c84Var2 = this;
                    runnable2 = runnable;
                    c84Var = c84Var2;
                    if (unsafe4.compareAndSwapObject(c84Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(c84Var, j) == null) {
                        this = c84Var;
                        runnable = runnable2;
                    }
                }
                this = c84Var;
                runnable = runnable2;
            } else {
                c84Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof rk6) {
                    rk6 rk6Var = (rk6) objectVolatile;
                    int a = rk6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        rk6 c = rk6Var.c();
                        do {
                            unsafe2 = cy.a;
                            if (!unsafe2.compareAndSwapObject(c84Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(c84Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = c84Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == tod.b) {
                        break;
                    }
                    rk6 rk6Var2 = new rk6(8, true);
                    rk6Var2.a((Runnable) objectVolatile);
                    rk6Var2.a(runnable2);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(c84Var, r, objectVolatile, rk6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(c84Var, j) == objectVolatile);
                    this = c84Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread m();

    public final boolean n() {
        kt ktVar = this.e;
        if (ktVar != null ? ktVar.isEmpty() : true) {
            Unsafe unsafe = cy.a;
            b84 b84Var = (b84) unsafe.getObjectVolatile(this, h);
            if (b84Var != null && b84Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof rk6) {
                    long longVolatile = unsafe.getLongVolatile((rk6) objectVolatile, rk6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == tod.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, a84 a84Var) {
        wd3.w.p(j, a84Var);
    }

    public final void p(long j, a84 a84Var) {
        c84 c84Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = cy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            c84Var = this;
            c = 1;
        } else {
            b84 b84Var = (b84) unsafe2.getObjectVolatile(this, j2);
            if (b84Var == null) {
                b84 b84Var2 = new b84();
                b84Var2.c = j;
                while (true) {
                    unsafe = cy.a;
                    c84Var = this;
                    if (unsafe.compareAndSwapObject(c84Var, h, (Object) null, b84Var2) || unsafe.getObjectVolatile(c84Var, j2) != null) {
                        break;
                    } else {
                        this = c84Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(c84Var, j2);
                objectVolatile.getClass();
                b84Var = (b84) objectVolatile;
                unsafe2 = unsafe;
            } else {
                c84Var = this;
            }
            c = a84Var.c(j, b84Var, c84Var);
        }
        if (c != 0) {
            if (c == 1) {
                c84Var.o(j, a84Var);
                return;
            } else {
                if (c != 2) {
                    prb.b("unexpected result");
                    return;
                }
                return;
            }
        }
        b84 b84Var3 = (b84) unsafe2.getObjectVolatile(c84Var, j2);
        if (b84Var3 != null) {
            synchronized (b84Var3) {
                a84[] a84VarArr = b84Var3.a;
                r12 = a84VarArr != null ? a84VarArr[0] : null;
            }
        }
        if (r12 != a84Var || Thread.currentThread() == (m = c84Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // x74
    public void shutdown() {
        yk9 yk9Var;
        Unsafe unsafe;
        a84 d;
        k1c.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        yk9 yk9Var2 = tod.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                yk9Var = yk9Var2;
                if (!(objectVolatile instanceof rk6)) {
                    if (objectVolatile == yk9Var) {
                        break;
                    }
                    rk6 rk6Var = new rk6(8, true);
                    rk6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, rk6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    yk9Var2 = yk9Var;
                } else {
                    ((rk6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    yk9Var = yk9Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, yk9Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        yk9Var2 = yk9Var;
                    }
                }
                yk9Var2 = yk9Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            b84 b84Var = (b84) cy.a.getObjectVolatile(this, h);
            if (b84Var == null) {
                return;
            }
            synchronized (b84Var) {
                d = b84Var.b() > 0 ? b84Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
