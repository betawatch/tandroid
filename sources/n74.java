// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class n74 extends i74 implements fg3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = cy.a;
        r = unsafe.objectFieldOffset(n74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(n74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(n74.class.getDeclaredField("_isCompleted$volatile"));
    }

    public or3 a(long j, b1c b1cVar, tz2 tz2Var) {
        return ld3.a.a(j, b1cVar, tz2Var);
    }

    @Override // fg3
    public final void b(long j, gc1 gc1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            j74 j74Var = new j74(this, j2 + nanoTime, gc1Var);
            p(nanoTime, j74Var);
            gc1Var.v(new bc1(j74Var, (byte) 2));
        }
    }

    @Override // wz2
    public final void c(tz2 tz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // i74
    public final long h() {
        Unsafe unsafe;
        n74 n74Var;
        Unsafe unsafe2;
        Runnable runnable;
        l74 l74Var;
        sv2 sv2Var = ymd.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof uj6)) {
                        n74Var = this;
                        if (objectVolatile == sv2Var) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(n74Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(n74Var, j) == objectVolatile);
                        this = n74Var;
                    } else {
                        uj6 uj6Var = (uj6) objectVolatile;
                        Object d = uj6Var.d();
                        if (d != uj6.e) {
                            Runnable runnable2 = (Runnable) d;
                            n74Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        uj6 c = uj6Var.c();
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            n74Var = this;
                            if (!unsafe3.compareAndSwapObject(n74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(n74Var, j) == objectVolatile) {
                                this = n74Var;
                            }
                        }
                        this = n74Var;
                    }
                } else {
                    n74Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            jt jtVar = n74Var.e;
            if (((jtVar == null || jtVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(n74Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof uj6) {
                        long longVolatile = unsafe2.getLongVolatile((uj6) objectVolatile2, uj6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == sv2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                m74 m74Var = (m74) unsafe.getObjectVolatile(n74Var, h);
                if (m74Var != null) {
                    synchronized (m74Var) {
                        l74[] l74VarArr = m74Var.a;
                        l74Var = l74VarArr != null ? l74VarArr[0] : null;
                    }
                    if (l74Var != null) {
                        long nanoTime = l74Var.a - System.nanoTime();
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
            kd3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        l74 l74Var;
        m74 m74Var = (m74) cy.a.getObjectVolatile(this, h);
        if (m74Var == null || m74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (m74Var) {
                l74[] l74VarArr = m74Var.a;
                l74 l74Var2 = l74VarArr != null ? l74VarArr[0] : null;
                if (l74Var2 != null) {
                    l74Var = ((nanoTime - l74Var2.a) > 0L ? 1 : ((nanoTime - l74Var2.a) == 0L ? 0 : -1)) >= 0 ? l(l74Var2) : false ? m74Var.d(0) : null;
                }
            }
        } while (l74Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        n74 n74Var;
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
                    n74 n74Var2 = this;
                    runnable2 = runnable;
                    n74Var = n74Var2;
                    if (unsafe4.compareAndSwapObject(n74Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(n74Var, j) == null) {
                        this = n74Var;
                        runnable = runnable2;
                    }
                }
                this = n74Var;
                runnable = runnable2;
            } else {
                n74Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof uj6) {
                    uj6 uj6Var = (uj6) objectVolatile;
                    int a = uj6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        uj6 c = uj6Var.c();
                        do {
                            unsafe2 = cy.a;
                            if (!unsafe2.compareAndSwapObject(n74Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(n74Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = n74Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == ymd.b) {
                        break;
                    }
                    uj6 uj6Var2 = new uj6(8, true);
                    uj6Var2.a((Runnable) objectVolatile);
                    uj6Var2.a(runnable2);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(n74Var, r, objectVolatile, uj6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(n74Var, j) == objectVolatile);
                    this = n74Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread m();

    public final boolean n() {
        jt jtVar = this.e;
        if (jtVar != null ? jtVar.isEmpty() : true) {
            Unsafe unsafe = cy.a;
            m74 m74Var = (m74) unsafe.getObjectVolatile(this, h);
            if (m74Var != null && m74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof uj6) {
                    long longVolatile = unsafe.getLongVolatile((uj6) objectVolatile, uj6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == ymd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, l74 l74Var) {
        kd3.w.p(j, l74Var);
    }

    public final void p(long j, l74 l74Var) {
        n74 n74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = cy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            n74Var = this;
            c = 1;
        } else {
            m74 m74Var = (m74) unsafe2.getObjectVolatile(this, j2);
            if (m74Var == null) {
                m74 m74Var2 = new m74();
                m74Var2.c = j;
                while (true) {
                    unsafe = cy.a;
                    n74Var = this;
                    if (unsafe.compareAndSwapObject(n74Var, h, (Object) null, m74Var2) || unsafe.getObjectVolatile(n74Var, j2) != null) {
                        break;
                    } else {
                        this = n74Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(n74Var, j2);
                objectVolatile.getClass();
                m74Var = (m74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                n74Var = this;
            }
            c = l74Var.c(j, m74Var, n74Var);
        }
        if (c != 0) {
            if (c == 1) {
                n74Var.o(j, l74Var);
                return;
            } else {
                if (c != 2) {
                    bqb.d("unexpected result");
                    return;
                }
                return;
            }
        }
        m74 m74Var3 = (m74) unsafe2.getObjectVolatile(n74Var, j2);
        if (m74Var3 != null) {
            synchronized (m74Var3) {
                l74[] l74VarArr = m74Var3.a;
                r12 = l74VarArr != null ? l74VarArr[0] : null;
            }
        }
        if (r12 != l74Var || Thread.currentThread() == (m = n74Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // i74
    public void shutdown() {
        sv2 sv2Var;
        Unsafe unsafe;
        l74 d;
        rzb.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        sv2 sv2Var2 = ymd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                sv2Var = sv2Var2;
                if (!(objectVolatile instanceof uj6)) {
                    if (objectVolatile == sv2Var) {
                        break;
                    }
                    uj6 uj6Var = new uj6(8, true);
                    uj6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, uj6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    sv2Var2 = sv2Var;
                } else {
                    ((uj6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    sv2Var = sv2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, sv2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        sv2Var2 = sv2Var;
                    }
                }
                sv2Var2 = sv2Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            m74 m74Var = (m74) cy.a.getObjectVolatile(this, h);
            if (m74Var == null) {
                return;
            }
            synchronized (m74Var) {
                d = m74Var.b() > 0 ? m74Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
