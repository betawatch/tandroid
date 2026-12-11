// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class m74 extends h74 implements eg3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = ay.a;
        r = unsafe.objectFieldOffset(m74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(m74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(m74.class.getDeclaredField("_isCompleted$volatile"));
    }

    public nr3 a(long j, w0c w0cVar, qz2 qz2Var) {
        return jd3.a.a(j, w0cVar, qz2Var);
    }

    @Override // eg3
    public final void b(long j, gc1 gc1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            i74 i74Var = new i74(this, j2 + nanoTime, gc1Var);
            p(nanoTime, i74Var);
            gc1Var.v(new bc1(i74Var, (byte) 2));
        }
    }

    @Override // tz2
    public final void c(qz2 qz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // h74
    public final long h() {
        Unsafe unsafe;
        m74 m74Var;
        Unsafe unsafe2;
        Runnable runnable;
        k74 k74Var;
        qv2 qv2Var = rmd.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = ay.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof tj6)) {
                        m74Var = this;
                        if (objectVolatile == qv2Var) {
                            break;
                        }
                        do {
                            unsafe2 = ay.a;
                            if (unsafe2.compareAndSwapObject(m74Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(m74Var, j) == objectVolatile);
                        this = m74Var;
                    } else {
                        tj6 tj6Var = (tj6) objectVolatile;
                        Object d = tj6Var.d();
                        if (d != tj6.e) {
                            Runnable runnable2 = (Runnable) d;
                            m74Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        tj6 c = tj6Var.c();
                        while (true) {
                            Unsafe unsafe3 = ay.a;
                            m74Var = this;
                            if (!unsafe3.compareAndSwapObject(m74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(m74Var, j) == objectVolatile) {
                                this = m74Var;
                            }
                        }
                        this = m74Var;
                    }
                } else {
                    m74Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            jt jtVar = m74Var.e;
            if (((jtVar == null || jtVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(m74Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof tj6) {
                        long longVolatile = unsafe2.getLongVolatile((tj6) objectVolatile2, tj6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == qv2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                l74 l74Var = (l74) unsafe.getObjectVolatile(m74Var, h);
                if (l74Var != null) {
                    synchronized (l74Var) {
                        k74[] k74VarArr = l74Var.a;
                        k74Var = k74VarArr != null ? k74VarArr[0] : null;
                    }
                    if (k74Var != null) {
                        long nanoTime = k74Var.a - System.nanoTime();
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
            id3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        k74 k74Var;
        l74 l74Var = (l74) ay.a.getObjectVolatile(this, h);
        if (l74Var == null || l74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (l74Var) {
                k74[] k74VarArr = l74Var.a;
                k74 k74Var2 = k74VarArr != null ? k74VarArr[0] : null;
                if (k74Var2 != null) {
                    k74Var = ((nanoTime - k74Var2.a) > 0L ? 1 : ((nanoTime - k74Var2.a) == 0L ? 0 : -1)) >= 0 ? l(k74Var2) : false ? l74Var.d(0) : null;
                }
            }
        } while (k74Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        m74 m74Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = ay.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = ay.a;
                    m74 m74Var2 = this;
                    runnable2 = runnable;
                    m74Var = m74Var2;
                    if (unsafe4.compareAndSwapObject(m74Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(m74Var, j) == null) {
                        this = m74Var;
                        runnable = runnable2;
                    }
                }
                this = m74Var;
                runnable = runnable2;
            } else {
                m74Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof tj6) {
                    tj6 tj6Var = (tj6) objectVolatile;
                    int a = tj6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        tj6 c = tj6Var.c();
                        do {
                            unsafe2 = ay.a;
                            if (!unsafe2.compareAndSwapObject(m74Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(m74Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = m74Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == rmd.b) {
                        break;
                    }
                    tj6 tj6Var2 = new tj6(8, true);
                    tj6Var2.a((Runnable) objectVolatile);
                    tj6Var2.a(runnable2);
                    do {
                        unsafe = ay.a;
                        if (unsafe.compareAndSwapObject(m74Var, r, objectVolatile, tj6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(m74Var, j) == objectVolatile);
                    this = m74Var;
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
            Unsafe unsafe = ay.a;
            l74 l74Var = (l74) unsafe.getObjectVolatile(this, h);
            if (l74Var != null && l74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof tj6) {
                    long longVolatile = unsafe.getLongVolatile((tj6) objectVolatile, tj6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == rmd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, k74 k74Var) {
        id3.w.p(j, k74Var);
    }

    public final void p(long j, k74 k74Var) {
        m74 m74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = ay.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            m74Var = this;
            c = 1;
        } else {
            l74 l74Var = (l74) unsafe2.getObjectVolatile(this, j2);
            if (l74Var == null) {
                l74 l74Var2 = new l74();
                l74Var2.c = j;
                while (true) {
                    unsafe = ay.a;
                    m74Var = this;
                    if (unsafe.compareAndSwapObject(m74Var, h, (Object) null, l74Var2) || unsafe.getObjectVolatile(m74Var, j2) != null) {
                        break;
                    } else {
                        this = m74Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(m74Var, j2);
                objectVolatile.getClass();
                l74Var = (l74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                m74Var = this;
            }
            c = k74Var.c(j, l74Var, m74Var);
        }
        if (c != 0) {
            if (c == 1) {
                m74Var.o(j, k74Var);
                return;
            } else {
                if (c != 2) {
                    xpb.d("unexpected result");
                    return;
                }
                return;
            }
        }
        l74 l74Var3 = (l74) unsafe2.getObjectVolatile(m74Var, j2);
        if (l74Var3 != null) {
            synchronized (l74Var3) {
                k74[] k74VarArr = l74Var3.a;
                r12 = k74VarArr != null ? k74VarArr[0] : null;
            }
        }
        if (r12 != k74Var || Thread.currentThread() == (m = m74Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // h74
    public void shutdown() {
        qv2 qv2Var;
        Unsafe unsafe;
        k74 d;
        mzb.a.set(null);
        ay.a.putIntVolatile(this, n, 1);
        qv2 qv2Var2 = rmd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ay.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                qv2Var = qv2Var2;
                if (!(objectVolatile instanceof tj6)) {
                    if (objectVolatile == qv2Var) {
                        break;
                    }
                    tj6 tj6Var = new tj6(8, true);
                    tj6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ay.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, tj6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    qv2Var2 = qv2Var;
                } else {
                    ((tj6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ay.a;
                    qv2Var = qv2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, qv2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        qv2Var2 = qv2Var;
                    }
                }
                qv2Var2 = qv2Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            l74 l74Var = (l74) ay.a.getObjectVolatile(this, h);
            if (l74Var == null) {
                return;
            }
            synchronized (l74Var) {
                d = l74Var.b() > 0 ? l74Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
