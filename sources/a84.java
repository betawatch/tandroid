// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class a84 extends v74 implements og3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = cy.a;
        r = unsafe.objectFieldOffset(a84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(a84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(a84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // og3
    public hs3 a(long j, p5c p5cVar, a03 a03Var) {
        return rd3.a.a(j, p5cVar, a03Var);
    }

    @Override // og3
    public final void b(long j, gc1 gc1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            w74 w74Var = new w74(this, j2 + nanoTime, gc1Var);
            q(nanoTime, w74Var);
            gc1Var.v(new bc1(w74Var, (byte) 2));
        }
    }

    @Override // d03
    public final void d(a03 a03Var, Runnable runnable) {
        k(runnable);
    }

    @Override // v74
    public final long i() {
        Unsafe unsafe;
        a84 a84Var;
        Unsafe unsafe2;
        Runnable runnable;
        y74 y74Var;
        kf3 kf3Var = csd.b;
        long j = r;
        if (!j()) {
            l();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof gl6)) {
                        a84Var = this;
                        if (objectVolatile == kf3Var) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(a84Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(a84Var, j) == objectVolatile);
                        this = a84Var;
                    } else {
                        gl6 gl6Var = (gl6) objectVolatile;
                        Object d = gl6Var.d();
                        if (d != gl6.e) {
                            Runnable runnable2 = (Runnable) d;
                            a84Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        gl6 c = gl6Var.c();
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            a84Var = this;
                            if (!unsafe3.compareAndSwapObject(a84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(a84Var, j) == objectVolatile) {
                                this = a84Var;
                            }
                        }
                        this = a84Var;
                    }
                } else {
                    a84Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kt ktVar = a84Var.e;
            if (((ktVar == null || ktVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(a84Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof gl6) {
                        long longVolatile = unsafe2.getLongVolatile((gl6) objectVolatile2, gl6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == kf3Var) {
                        return Long.MAX_VALUE;
                    }
                }
                z74 z74Var = (z74) unsafe.getObjectVolatile(a84Var, h);
                if (z74Var != null) {
                    synchronized (z74Var) {
                        y74[] y74VarArr = z74Var.a;
                        y74Var = y74VarArr != null ? y74VarArr[0] : null;
                    }
                    if (y74Var != null) {
                        long nanoTime = y74Var.a - System.nanoTime();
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

    public void k(Runnable runnable) {
        l();
        if (!m(runnable)) {
            qd3.w.k(runnable);
            return;
        }
        Thread n2 = n();
        if (Thread.currentThread() != n2) {
            LockSupport.unpark(n2);
        }
    }

    public final void l() {
        y74 y74Var;
        z74 z74Var = (z74) cy.a.getObjectVolatile(this, h);
        if (z74Var == null || z74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (z74Var) {
                y74[] y74VarArr = z74Var.a;
                y74 y74Var2 = y74VarArr != null ? y74VarArr[0] : null;
                if (y74Var2 != null) {
                    y74Var = ((nanoTime - y74Var2.a) > 0L ? 1 : ((nanoTime - y74Var2.a) == 0L ? 0 : -1)) >= 0 ? m(y74Var2) : false ? z74Var.d(0) : null;
                }
            }
        } while (y74Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(Runnable runnable) {
        a84 a84Var;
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
                    a84 a84Var2 = this;
                    runnable2 = runnable;
                    a84Var = a84Var2;
                    if (unsafe4.compareAndSwapObject(a84Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(a84Var, j) == null) {
                        this = a84Var;
                        runnable = runnable2;
                    }
                }
                this = a84Var;
                runnable = runnable2;
            } else {
                a84Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof gl6) {
                    gl6 gl6Var = (gl6) objectVolatile;
                    int a = gl6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        gl6 c = gl6Var.c();
                        do {
                            unsafe2 = cy.a;
                            if (!unsafe2.compareAndSwapObject(a84Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(a84Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = a84Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == csd.b) {
                        break;
                    }
                    gl6 gl6Var2 = new gl6(8, true);
                    gl6Var2.a((Runnable) objectVolatile);
                    gl6Var2.a(runnable2);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(a84Var, r, objectVolatile, gl6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(a84Var, j) == objectVolatile);
                    this = a84Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread n();

    public final boolean o() {
        kt ktVar = this.e;
        if (ktVar != null ? ktVar.isEmpty() : true) {
            Unsafe unsafe = cy.a;
            z74 z74Var = (z74) unsafe.getObjectVolatile(this, h);
            if (z74Var != null && z74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof gl6) {
                    long longVolatile = unsafe.getLongVolatile((gl6) objectVolatile, gl6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == csd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void p(long j, y74 y74Var) {
        qd3.w.q(j, y74Var);
    }

    public final void q(long j, y74 y74Var) {
        a84 a84Var;
        int c;
        Unsafe unsafe;
        Thread n2;
        long j2 = h;
        Unsafe unsafe2 = cy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            a84Var = this;
            c = 1;
        } else {
            z74 z74Var = (z74) unsafe2.getObjectVolatile(this, j2);
            if (z74Var == null) {
                z74 z74Var2 = new z74();
                z74Var2.c = j;
                while (true) {
                    unsafe = cy.a;
                    a84Var = this;
                    if (unsafe.compareAndSwapObject(a84Var, h, (Object) null, z74Var2) || unsafe.getObjectVolatile(a84Var, j2) != null) {
                        break;
                    } else {
                        this = a84Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(a84Var, j2);
                objectVolatile.getClass();
                z74Var = (z74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                a84Var = this;
            }
            c = y74Var.c(j, z74Var, a84Var);
        }
        if (c != 0) {
            if (c == 1) {
                a84Var.p(j, y74Var);
                return;
            } else {
                if (c != 2) {
                    cub.b("unexpected result");
                    return;
                }
                return;
            }
        }
        z74 z74Var3 = (z74) unsafe2.getObjectVolatile(a84Var, j2);
        if (z74Var3 != null) {
            synchronized (z74Var3) {
                y74[] y74VarArr = z74Var3.a;
                r12 = y74VarArr != null ? y74VarArr[0] : null;
            }
        }
        if (r12 != y74Var || Thread.currentThread() == (n2 = a84Var.n())) {
            return;
        }
        LockSupport.unpark(n2);
    }

    @Override // v74
    public void shutdown() {
        kf3 kf3Var;
        Unsafe unsafe;
        y74 d;
        y3c.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        kf3 kf3Var2 = csd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                kf3Var = kf3Var2;
                if (!(objectVolatile instanceof gl6)) {
                    if (objectVolatile == kf3Var) {
                        break;
                    }
                    gl6 gl6Var = new gl6(8, true);
                    gl6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, gl6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    kf3Var2 = kf3Var;
                } else {
                    ((gl6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    kf3Var = kf3Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, kf3Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        kf3Var2 = kf3Var;
                    }
                }
                kf3Var2 = kf3Var;
            }
        }
        while (i() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            z74 z74Var = (z74) cy.a.getObjectVolatile(this, h);
            if (z74Var == null) {
                return;
            }
            synchronized (z74Var) {
                d = z74Var.b() > 0 ? z74Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                p(nanoTime, d);
            }
        }
    }
}
