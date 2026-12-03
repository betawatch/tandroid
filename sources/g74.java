// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class g74 extends b74 implements wf3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = rx.a;
        r = unsafe.objectFieldOffset(g74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(g74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(g74.class.getDeclaredField("_isCompleted$volatile"));
    }

    public gr3 a(long j, kyb kybVar, kz2 kz2Var) {
        return bd3.a.a(j, kybVar, kz2Var);
    }

    @Override // wf3
    public final void b(long j, wb1 wb1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            c74 c74Var = new c74(this, j2 + nanoTime, wb1Var);
            p(nanoTime, c74Var);
            wb1Var.v(new rb1(c74Var, (byte) 2));
        }
    }

    @Override // nz2
    public final void c(kz2 kz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // b74
    public final long h() {
        Unsafe unsafe;
        g74 g74Var;
        Unsafe unsafe2;
        Runnable runnable;
        e74 e74Var;
        ju5 ju5Var = kkd.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = rx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof ai6)) {
                        g74Var = this;
                        if (objectVolatile == ju5Var) {
                            break;
                        }
                        do {
                            unsafe2 = rx.a;
                            if (unsafe2.compareAndSwapObject(g74Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(g74Var, j) == objectVolatile);
                        this = g74Var;
                    } else {
                        ai6 ai6Var = (ai6) objectVolatile;
                        Object d = ai6Var.d();
                        if (d != ai6.e) {
                            Runnable runnable2 = (Runnable) d;
                            g74Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        ai6 c = ai6Var.c();
                        while (true) {
                            Unsafe unsafe3 = rx.a;
                            g74Var = this;
                            if (!unsafe3.compareAndSwapObject(g74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(g74Var, j) == objectVolatile) {
                                this = g74Var;
                            }
                        }
                        this = g74Var;
                    }
                } else {
                    g74Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            xs xsVar = g74Var.e;
            if (((xsVar == null || xsVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(g74Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof ai6) {
                        long longVolatile = unsafe2.getLongVolatile((ai6) objectVolatile2, ai6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == ju5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                f74 f74Var = (f74) unsafe.getObjectVolatile(g74Var, h);
                if (f74Var != null) {
                    synchronized (f74Var) {
                        e74[] e74VarArr = f74Var.a;
                        e74Var = e74VarArr != null ? e74VarArr[0] : null;
                    }
                    if (e74Var != null) {
                        long nanoTime = e74Var.a - System.nanoTime();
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
            ad3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        e74 e74Var;
        f74 f74Var = (f74) rx.a.getObjectVolatile(this, h);
        if (f74Var == null || f74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (f74Var) {
                e74[] e74VarArr = f74Var.a;
                e74 e74Var2 = e74VarArr != null ? e74VarArr[0] : null;
                if (e74Var2 != null) {
                    e74Var = ((nanoTime - e74Var2.a) > 0L ? 1 : ((nanoTime - e74Var2.a) == 0L ? 0 : -1)) >= 0 ? l(e74Var2) : false ? f74Var.d(0) : null;
                }
            }
        } while (e74Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        g74 g74Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = rx.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = rx.a;
                    g74 g74Var2 = this;
                    runnable2 = runnable;
                    g74Var = g74Var2;
                    if (unsafe4.compareAndSwapObject(g74Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(g74Var, j) == null) {
                        this = g74Var;
                        runnable = runnable2;
                    }
                }
                this = g74Var;
                runnable = runnable2;
            } else {
                g74Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof ai6) {
                    ai6 ai6Var = (ai6) objectVolatile;
                    int a = ai6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        ai6 c = ai6Var.c();
                        do {
                            unsafe2 = rx.a;
                            if (!unsafe2.compareAndSwapObject(g74Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(g74Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = g74Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == kkd.b) {
                        break;
                    }
                    ai6 ai6Var2 = new ai6(8, true);
                    ai6Var2.a((Runnable) objectVolatile);
                    ai6Var2.a(runnable2);
                    do {
                        unsafe = rx.a;
                        if (unsafe.compareAndSwapObject(g74Var, r, objectVolatile, ai6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(g74Var, j) == objectVolatile);
                    this = g74Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread m();

    public final boolean n() {
        xs xsVar = this.e;
        if (xsVar != null ? xsVar.isEmpty() : true) {
            Unsafe unsafe = rx.a;
            f74 f74Var = (f74) unsafe.getObjectVolatile(this, h);
            if (f74Var != null && f74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof ai6) {
                    long longVolatile = unsafe.getLongVolatile((ai6) objectVolatile, ai6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == kkd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, e74 e74Var) {
        ad3.w.p(j, e74Var);
    }

    public final void p(long j, e74 e74Var) {
        g74 g74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = rx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            g74Var = this;
            c = 1;
        } else {
            f74 f74Var = (f74) unsafe2.getObjectVolatile(this, j2);
            if (f74Var == null) {
                f74 f74Var2 = new f74();
                f74Var2.c = j;
                while (true) {
                    unsafe = rx.a;
                    g74Var = this;
                    if (unsafe.compareAndSwapObject(g74Var, h, (Object) null, f74Var2) || unsafe.getObjectVolatile(g74Var, j2) != null) {
                        break;
                    } else {
                        this = g74Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(g74Var, j2);
                objectVolatile.getClass();
                f74Var = (f74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                g74Var = this;
            }
            c = e74Var.c(j, f74Var, g74Var);
        }
        if (c != 0) {
            if (c == 1) {
                g74Var.o(j, e74Var);
                return;
            } else {
                if (c != 2) {
                    knb.g("unexpected result");
                    return;
                }
                return;
            }
        }
        f74 f74Var3 = (f74) unsafe2.getObjectVolatile(g74Var, j2);
        if (f74Var3 != null) {
            synchronized (f74Var3) {
                e74[] e74VarArr = f74Var3.a;
                r12 = e74VarArr != null ? e74VarArr[0] : null;
            }
        }
        if (r12 != e74Var || Thread.currentThread() == (m = g74Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // b74
    public void shutdown() {
        ju5 ju5Var;
        Unsafe unsafe;
        e74 d;
        zwb.a.set(null);
        rx.a.putIntVolatile(this, n, 1);
        ju5 ju5Var2 = kkd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = rx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                ju5Var = ju5Var2;
                if (!(objectVolatile instanceof ai6)) {
                    if (objectVolatile == ju5Var) {
                        break;
                    }
                    ai6 ai6Var = new ai6(8, true);
                    ai6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = rx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, ai6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    ju5Var2 = ju5Var;
                } else {
                    ((ai6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    ju5Var = ju5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, ju5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        ju5Var2 = ju5Var;
                    }
                }
                ju5Var2 = ju5Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            f74 f74Var = (f74) rx.a.getObjectVolatile(this, h);
            if (f74Var == null) {
                return;
            }
            synchronized (f74Var) {
                d = f74Var.b() > 0 ? f74Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
