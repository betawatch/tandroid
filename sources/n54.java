// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class n54 extends i54 implements ee3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = ex.a;
        r = unsafe.objectFieldOffset(n54.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(n54.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(n54.class.getDeclaredField("_isCompleted$volatile"));
    }

    public op3 a(long j, dvb dvbVar, vx2 vx2Var) {
        return kb3.a.a(j, dvbVar, vx2Var);
    }

    @Override // ee3
    public final void b(long j, xa1 xa1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            j54 j54Var = new j54(this, j2 + nanoTime, xa1Var);
            p(nanoTime, j54Var);
            xa1Var.v(new sa1(j54Var, (byte) 2));
        }
    }

    @Override // yx2
    public final void c(vx2 vx2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // i54
    public final long h() {
        Unsafe unsafe;
        n54 n54Var;
        Unsafe unsafe2;
        Runnable runnable;
        l54 l54Var;
        px5 px5Var = pgd.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = ex.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof cf6)) {
                        n54Var = this;
                        if (objectVolatile == px5Var) {
                            break;
                        }
                        do {
                            unsafe2 = ex.a;
                            if (unsafe2.compareAndSwapObject(n54Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(n54Var, j) == objectVolatile);
                        this = n54Var;
                    } else {
                        cf6 cf6Var = (cf6) objectVolatile;
                        Object d = cf6Var.d();
                        if (d != cf6.e) {
                            Runnable runnable2 = (Runnable) d;
                            n54Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        cf6 c = cf6Var.c();
                        while (true) {
                            Unsafe unsafe3 = ex.a;
                            n54Var = this;
                            if (!unsafe3.compareAndSwapObject(n54Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(n54Var, j) == objectVolatile) {
                                this = n54Var;
                            }
                        }
                        this = n54Var;
                    }
                } else {
                    n54Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ks ksVar = n54Var.e;
            if (((ksVar == null || ksVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(n54Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof cf6) {
                        long longVolatile = unsafe2.getLongVolatile((cf6) objectVolatile2, cf6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == px5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                m54 m54Var = (m54) unsafe.getObjectVolatile(n54Var, h);
                if (m54Var != null) {
                    synchronized (m54Var) {
                        l54[] l54VarArr = m54Var.a;
                        l54Var = l54VarArr != null ? l54VarArr[0] : null;
                    }
                    if (l54Var != null) {
                        long nanoTime = l54Var.a - System.nanoTime();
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
            jb3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        l54 l54Var;
        m54 m54Var = (m54) ex.a.getObjectVolatile(this, h);
        if (m54Var == null || m54Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (m54Var) {
                l54[] l54VarArr = m54Var.a;
                l54 l54Var2 = l54VarArr != null ? l54VarArr[0] : null;
                if (l54Var2 != null) {
                    l54Var = ((nanoTime - l54Var2.a) > 0L ? 1 : ((nanoTime - l54Var2.a) == 0L ? 0 : -1)) >= 0 ? l(l54Var2) : false ? m54Var.d(0) : null;
                }
            }
        } while (l54Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        n54 n54Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = ex.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = ex.a;
                    n54 n54Var2 = this;
                    runnable2 = runnable;
                    n54Var = n54Var2;
                    if (unsafe4.compareAndSwapObject(n54Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(n54Var, j) == null) {
                        this = n54Var;
                        runnable = runnable2;
                    }
                }
                this = n54Var;
                runnable = runnable2;
            } else {
                n54Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof cf6) {
                    cf6 cf6Var = (cf6) objectVolatile;
                    int a = cf6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        cf6 c = cf6Var.c();
                        do {
                            unsafe2 = ex.a;
                            if (!unsafe2.compareAndSwapObject(n54Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(n54Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = n54Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == pgd.b) {
                        break;
                    }
                    cf6 cf6Var2 = new cf6(8, true);
                    cf6Var2.a((Runnable) objectVolatile);
                    cf6Var2.a(runnable2);
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(n54Var, r, objectVolatile, cf6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(n54Var, j) == objectVolatile);
                    this = n54Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread m();

    public final boolean n() {
        ks ksVar = this.e;
        if (ksVar != null ? ksVar.isEmpty() : true) {
            Unsafe unsafe = ex.a;
            m54 m54Var = (m54) unsafe.getObjectVolatile(this, h);
            if (m54Var != null && m54Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof cf6) {
                    long longVolatile = unsafe.getLongVolatile((cf6) objectVolatile, cf6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == pgd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, l54 l54Var) {
        jb3.w.p(j, l54Var);
    }

    public final void p(long j, l54 l54Var) {
        n54 n54Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = ex.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            n54Var = this;
            c = 1;
        } else {
            m54 m54Var = (m54) unsafe2.getObjectVolatile(this, j2);
            if (m54Var == null) {
                m54 m54Var2 = new m54();
                m54Var2.c = j;
                while (true) {
                    unsafe = ex.a;
                    n54Var = this;
                    if (unsafe.compareAndSwapObject(n54Var, h, (Object) null, m54Var2) || unsafe.getObjectVolatile(n54Var, j2) != null) {
                        break;
                    } else {
                        this = n54Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(n54Var, j2);
                objectVolatile.getClass();
                m54Var = (m54) objectVolatile;
                unsafe2 = unsafe;
            } else {
                n54Var = this;
            }
            c = l54Var.c(j, m54Var, n54Var);
        }
        if (c != 0) {
            if (c == 1) {
                n54Var.o(j, l54Var);
                return;
            } else {
                if (c != 2) {
                    wtb.i("unexpected result");
                    return;
                }
                return;
            }
        }
        m54 m54Var3 = (m54) unsafe2.getObjectVolatile(n54Var, j2);
        if (m54Var3 != null) {
            synchronized (m54Var3) {
                l54[] l54VarArr = m54Var3.a;
                r12 = l54VarArr != null ? l54VarArr[0] : null;
            }
        }
        if (r12 != l54Var || Thread.currentThread() == (m = n54Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // i54
    public void shutdown() {
        px5 px5Var;
        Unsafe unsafe;
        l54 d;
        stb.a.set(null);
        ex.a.putIntVolatile(this, n, 1);
        px5 px5Var2 = pgd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ex.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                px5Var = px5Var2;
                if (!(objectVolatile instanceof cf6)) {
                    if (objectVolatile == px5Var) {
                        break;
                    }
                    cf6 cf6Var = new cf6(8, true);
                    cf6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, cf6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    px5Var2 = px5Var;
                } else {
                    ((cf6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    px5Var = px5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, px5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        px5Var2 = px5Var;
                    }
                }
                px5Var2 = px5Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            m54 m54Var = (m54) ex.a.getObjectVolatile(this, h);
            if (m54Var == null) {
                return;
            }
            synchronized (m54Var) {
                d = m54Var.b() > 0 ? m54Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
