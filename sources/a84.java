// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class a84 extends v74 implements rg3 {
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

    @Override // rg3
    public bs3 a(long j, n2c n2cVar, d03 d03Var) {
        return xd3.a.a(j, n2cVar, d03Var);
    }

    @Override // rg3
    public final void b(long j, jc1 jc1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            w74 w74Var = new w74(this, j2 + nanoTime, jc1Var);
            p(nanoTime, w74Var);
            jc1Var.v(new ec1(w74Var, (byte) 2));
        }
    }

    @Override // g03
    public final void c(d03 d03Var, Runnable runnable) {
        j(runnable);
    }

    @Override // v74
    public final long h() {
        Unsafe unsafe;
        a84 a84Var;
        Unsafe unsafe2;
        Runnable runnable;
        y74 y74Var;
        vk9 vk9Var = jod.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof pk6)) {
                        a84Var = this;
                        if (objectVolatile == vk9Var) {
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
                        pk6 pk6Var = (pk6) objectVolatile;
                        Object d = pk6Var.d();
                        if (d != pk6.e) {
                            Runnable runnable2 = (Runnable) d;
                            a84Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        pk6 c = pk6Var.c();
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
                    if (objectVolatile2 instanceof pk6) {
                        long longVolatile = unsafe2.getLongVolatile((pk6) objectVolatile2, pk6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == vk9Var) {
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
                    y74Var = ((nanoTime - y74Var2.a) > 0L ? 1 : ((nanoTime - y74Var2.a) == 0L ? 0 : -1)) >= 0 ? l(y74Var2) : false ? z74Var.d(0) : null;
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
    public final boolean l(Runnable runnable) {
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
                if (objectVolatile instanceof pk6) {
                    pk6 pk6Var = (pk6) objectVolatile;
                    int a = pk6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        pk6 c = pk6Var.c();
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
                    if (objectVolatile == jod.b) {
                        break;
                    }
                    pk6 pk6Var2 = new pk6(8, true);
                    pk6Var2.a((Runnable) objectVolatile);
                    pk6Var2.a(runnable2);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(a84Var, r, objectVolatile, pk6Var2)) {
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

    public abstract Thread m();

    public final boolean n() {
        kt ktVar = this.e;
        if (ktVar != null ? ktVar.isEmpty() : true) {
            Unsafe unsafe = cy.a;
            z74 z74Var = (z74) unsafe.getObjectVolatile(this, h);
            if (z74Var != null && z74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof pk6) {
                    long longVolatile = unsafe.getLongVolatile((pk6) objectVolatile, pk6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == jod.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, y74 y74Var) {
        wd3.w.p(j, y74Var);
    }

    public final void p(long j, y74 y74Var) {
        a84 a84Var;
        int c;
        Unsafe unsafe;
        Thread m;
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
                a84Var.o(j, y74Var);
                return;
            } else {
                if (c != 2) {
                    irb.b("unexpected result");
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
        if (r12 != y74Var || Thread.currentThread() == (m = a84Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // v74
    public void shutdown() {
        vk9 vk9Var;
        Unsafe unsafe;
        y74 d;
        d1c.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        vk9 vk9Var2 = jod.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                vk9Var = vk9Var2;
                if (!(objectVolatile instanceof pk6)) {
                    if (objectVolatile == vk9Var) {
                        break;
                    }
                    pk6 pk6Var = new pk6(8, true);
                    pk6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, pk6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    vk9Var2 = vk9Var;
                } else {
                    ((pk6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    vk9Var = vk9Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, vk9Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        vk9Var2 = vk9Var;
                    }
                }
                vk9Var2 = vk9Var;
            }
        }
        while (h() <= 0) {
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
                o(nanoTime, d);
            }
        }
    }
}
