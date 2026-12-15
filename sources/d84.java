// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class d84 extends y74 implements rg3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = cy.a;
        r = unsafe.objectFieldOffset(d84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(d84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(d84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // rg3
    public es3 a(long j, z2c z2cVar, d03 d03Var) {
        return xd3.a.a(j, z2cVar, d03Var);
    }

    @Override // rg3
    public final void b(long j, jc1 jc1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            z74 z74Var = new z74(this, j2 + nanoTime, jc1Var);
            p(nanoTime, z74Var);
            jc1Var.v(new ec1(z74Var, (byte) 2));
        }
    }

    @Override // g03
    public final void c(d03 d03Var, Runnable runnable) {
        j(runnable);
    }

    @Override // y74
    public final long h() {
        Unsafe unsafe;
        d84 d84Var;
        Unsafe unsafe2;
        Runnable runnable;
        b84 b84Var;
        bl9 bl9Var = xod.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof uk6)) {
                        d84Var = this;
                        if (objectVolatile == bl9Var) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(d84Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(d84Var, j) == objectVolatile);
                        this = d84Var;
                    } else {
                        uk6 uk6Var = (uk6) objectVolatile;
                        Object d = uk6Var.d();
                        if (d != uk6.e) {
                            Runnable runnable2 = (Runnable) d;
                            d84Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        uk6 c = uk6Var.c();
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            d84Var = this;
                            if (!unsafe3.compareAndSwapObject(d84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(d84Var, j) == objectVolatile) {
                                this = d84Var;
                            }
                        }
                        this = d84Var;
                    }
                } else {
                    d84Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kt ktVar = d84Var.e;
            if (((ktVar == null || ktVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(d84Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof uk6) {
                        long longVolatile = unsafe2.getLongVolatile((uk6) objectVolatile2, uk6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == bl9Var) {
                        return Long.MAX_VALUE;
                    }
                }
                c84 c84Var = (c84) unsafe.getObjectVolatile(d84Var, h);
                if (c84Var != null) {
                    synchronized (c84Var) {
                        b84[] b84VarArr = c84Var.a;
                        b84Var = b84VarArr != null ? b84VarArr[0] : null;
                    }
                    if (b84Var != null) {
                        long nanoTime = b84Var.a - System.nanoTime();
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
        b84 b84Var;
        c84 c84Var = (c84) cy.a.getObjectVolatile(this, h);
        if (c84Var == null || c84Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (c84Var) {
                b84[] b84VarArr = c84Var.a;
                b84 b84Var2 = b84VarArr != null ? b84VarArr[0] : null;
                if (b84Var2 != null) {
                    b84Var = ((nanoTime - b84Var2.a) > 0L ? 1 : ((nanoTime - b84Var2.a) == 0L ? 0 : -1)) >= 0 ? l(b84Var2) : false ? c84Var.d(0) : null;
                }
            }
        } while (b84Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        d84 d84Var;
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
                    d84 d84Var2 = this;
                    runnable2 = runnable;
                    d84Var = d84Var2;
                    if (unsafe4.compareAndSwapObject(d84Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(d84Var, j) == null) {
                        this = d84Var;
                        runnable = runnable2;
                    }
                }
                this = d84Var;
                runnable = runnable2;
            } else {
                d84Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof uk6) {
                    uk6 uk6Var = (uk6) objectVolatile;
                    int a = uk6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        uk6 c = uk6Var.c();
                        do {
                            unsafe2 = cy.a;
                            if (!unsafe2.compareAndSwapObject(d84Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(d84Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = d84Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == xod.b) {
                        break;
                    }
                    uk6 uk6Var2 = new uk6(8, true);
                    uk6Var2.a((Runnable) objectVolatile);
                    uk6Var2.a(runnable2);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(d84Var, r, objectVolatile, uk6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(d84Var, j) == objectVolatile);
                    this = d84Var;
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
            c84 c84Var = (c84) unsafe.getObjectVolatile(this, h);
            if (c84Var != null && c84Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof uk6) {
                    long longVolatile = unsafe.getLongVolatile((uk6) objectVolatile, uk6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == xod.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, b84 b84Var) {
        wd3.w.p(j, b84Var);
    }

    public final void p(long j, b84 b84Var) {
        d84 d84Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = cy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            d84Var = this;
            c = 1;
        } else {
            c84 c84Var = (c84) unsafe2.getObjectVolatile(this, j2);
            if (c84Var == null) {
                c84 c84Var2 = new c84();
                c84Var2.c = j;
                while (true) {
                    unsafe = cy.a;
                    d84Var = this;
                    if (unsafe.compareAndSwapObject(d84Var, h, (Object) null, c84Var2) || unsafe.getObjectVolatile(d84Var, j2) != null) {
                        break;
                    } else {
                        this = d84Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(d84Var, j2);
                objectVolatile.getClass();
                c84Var = (c84) objectVolatile;
                unsafe2 = unsafe;
            } else {
                d84Var = this;
            }
            c = b84Var.c(j, c84Var, d84Var);
        }
        if (c != 0) {
            if (c == 1) {
                d84Var.o(j, b84Var);
                return;
            } else {
                if (c != 2) {
                    vrb.b("unexpected result");
                    return;
                }
                return;
            }
        }
        c84 c84Var3 = (c84) unsafe2.getObjectVolatile(d84Var, j2);
        if (c84Var3 != null) {
            synchronized (c84Var3) {
                b84[] b84VarArr = c84Var3.a;
                r12 = b84VarArr != null ? b84VarArr[0] : null;
            }
        }
        if (r12 != b84Var || Thread.currentThread() == (m = d84Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // y74
    public void shutdown() {
        bl9 bl9Var;
        Unsafe unsafe;
        b84 d;
        o1c.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        bl9 bl9Var2 = xod.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                bl9Var = bl9Var2;
                if (!(objectVolatile instanceof uk6)) {
                    if (objectVolatile == bl9Var) {
                        break;
                    }
                    uk6 uk6Var = new uk6(8, true);
                    uk6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, uk6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    bl9Var2 = bl9Var;
                } else {
                    ((uk6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    bl9Var = bl9Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, bl9Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        bl9Var2 = bl9Var;
                    }
                }
                bl9Var2 = bl9Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            c84 c84Var = (c84) cy.a.getObjectVolatile(this, h);
            if (c84Var == null) {
                return;
            }
            synchronized (c84Var) {
                d = c84Var.b() > 0 ? c84Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
