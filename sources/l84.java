// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class l84 extends g84 implements hh3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = ny.a;
        r = unsafe.objectFieldOffset(l84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(l84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(l84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // hh3
    public us3 a(long j, uqe uqeVar, jz2 jz2Var) {
        return rd3.a.a(j, uqeVar, jz2Var);
    }

    @Override // hh3
    public final void b(long j, mc1 mc1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            h84 h84Var = new h84(this, j2 + nanoTime, mc1Var);
            t(nanoTime, h84Var);
            mc1Var.v(new hc1(h84Var, (byte) 2));
        }
    }

    @Override // mz2
    public final void d(jz2 jz2Var, Runnable runnable) {
        n(runnable);
    }

    @Override // g84
    public final long l() {
        Unsafe unsafe;
        l84 l84Var;
        Unsafe unsafe2;
        Runnable runnable;
        j84 j84Var;
        mv2 mv2Var = cfg.b;
        long j = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = ny.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof pl6)) {
                        l84Var = this;
                        if (objectVolatile == mv2Var) {
                            break;
                        }
                        do {
                            unsafe2 = ny.a;
                            if (unsafe2.compareAndSwapObject(l84Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(l84Var, j) == objectVolatile);
                        this = l84Var;
                    } else {
                        pl6 pl6Var = (pl6) objectVolatile;
                        Object d = pl6Var.d();
                        if (d != pl6.e) {
                            Runnable runnable2 = (Runnable) d;
                            l84Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        pl6 c = pl6Var.c();
                        while (true) {
                            Unsafe unsafe3 = ny.a;
                            l84Var = this;
                            if (!unsafe3.compareAndSwapObject(l84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(l84Var, j) == objectVolatile) {
                                this = l84Var;
                            }
                        }
                        this = l84Var;
                    }
                } else {
                    l84Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            vt vtVar = l84Var.e;
            if (((vtVar == null || vtVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(l84Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof pl6) {
                        long longVolatile = unsafe2.getLongVolatile((pl6) objectVolatile2, pl6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == mv2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                k84 k84Var = (k84) unsafe.getObjectVolatile(l84Var, h);
                if (k84Var != null) {
                    synchronized (k84Var) {
                        j84[] j84VarArr = k84Var.a;
                        j84Var = j84VarArr != null ? j84VarArr[0] : null;
                    }
                    if (j84Var != null) {
                        long nanoTime = j84Var.a - System.nanoTime();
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

    public void n(Runnable runnable) {
        o();
        if (!p(runnable)) {
            qd3.w.n(runnable);
            return;
        }
        Thread q = q();
        if (Thread.currentThread() != q) {
            LockSupport.unpark(q);
        }
    }

    public final void o() {
        j84 j84Var;
        k84 k84Var = (k84) ny.a.getObjectVolatile(this, h);
        if (k84Var == null || k84Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (k84Var) {
                j84[] j84VarArr = k84Var.a;
                j84 j84Var2 = j84VarArr != null ? j84VarArr[0] : null;
                if (j84Var2 != null) {
                    j84Var = ((nanoTime - j84Var2.a) > 0L ? 1 : ((nanoTime - j84Var2.a) == 0L ? 0 : -1)) >= 0 ? p(j84Var2) : false ? k84Var.d(0) : null;
                }
            }
        } while (j84Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(Runnable runnable) {
        l84 l84Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = ny.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = ny.a;
                    l84 l84Var2 = this;
                    runnable2 = runnable;
                    l84Var = l84Var2;
                    if (unsafe4.compareAndSwapObject(l84Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(l84Var, j) == null) {
                        this = l84Var;
                        runnable = runnable2;
                    }
                }
                this = l84Var;
                runnable = runnable2;
            } else {
                l84Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof pl6) {
                    pl6 pl6Var = (pl6) objectVolatile;
                    int a = pl6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        pl6 c = pl6Var.c();
                        do {
                            unsafe2 = ny.a;
                            if (!unsafe2.compareAndSwapObject(l84Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(l84Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = l84Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == cfg.b) {
                        break;
                    }
                    pl6 pl6Var2 = new pl6(8, true);
                    pl6Var2.a((Runnable) objectVolatile);
                    pl6Var2.a(runnable2);
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(l84Var, r, objectVolatile, pl6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(l84Var, j) == objectVolatile);
                    this = l84Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread q();

    public final boolean r() {
        vt vtVar = this.e;
        if (vtVar != null ? vtVar.isEmpty() : true) {
            Unsafe unsafe = ny.a;
            k84 k84Var = (k84) unsafe.getObjectVolatile(this, h);
            if (k84Var != null && k84Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof pl6) {
                    long longVolatile = unsafe.getLongVolatile((pl6) objectVolatile, pl6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == cfg.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, j84 j84Var) {
        qd3.w.t(j, j84Var);
    }

    @Override // g84
    public void shutdown() {
        mv2 mv2Var;
        Unsafe unsafe;
        j84 d;
        cpe.a.set(null);
        ny.a.putIntVolatile(this, n, 1);
        mv2 mv2Var2 = cfg.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ny.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                mv2Var = mv2Var2;
                if (!(objectVolatile instanceof pl6)) {
                    if (objectVolatile == mv2Var) {
                        break;
                    }
                    pl6 pl6Var = new pl6(8, true);
                    pl6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, pl6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    mv2Var2 = mv2Var;
                } else {
                    ((pl6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    mv2Var = mv2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, mv2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        mv2Var2 = mv2Var;
                    }
                }
                mv2Var2 = mv2Var;
            }
        }
        while (l() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            k84 k84Var = (k84) ny.a.getObjectVolatile(this, h);
            if (k84Var == null) {
                return;
            }
            synchronized (k84Var) {
                d = k84Var.b() > 0 ? k84Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                s(nanoTime, d);
            }
        }
    }

    public final void t(long j, j84 j84Var) {
        l84 l84Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = ny.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            l84Var = this;
            c = 1;
        } else {
            k84 k84Var = (k84) unsafe2.getObjectVolatile(this, j2);
            if (k84Var == null) {
                k84 k84Var2 = new k84();
                k84Var2.c = j;
                while (true) {
                    unsafe = ny.a;
                    l84Var = this;
                    if (unsafe.compareAndSwapObject(l84Var, h, (Object) null, k84Var2) || unsafe.getObjectVolatile(l84Var, j2) != null) {
                        break;
                    } else {
                        this = l84Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(l84Var, j2);
                objectVolatile.getClass();
                k84Var = (k84) objectVolatile;
                unsafe2 = unsafe;
            } else {
                l84Var = this;
            }
            c = j84Var.c(j, k84Var, l84Var);
        }
        if (c != 0) {
            if (c == 1) {
                l84Var.s(j, j84Var);
                return;
            } else {
                if (c != 2) {
                    rfe.b("unexpected result");
                    return;
                }
                return;
            }
        }
        k84 k84Var3 = (k84) unsafe2.getObjectVolatile(l84Var, j2);
        if (k84Var3 != null) {
            synchronized (k84Var3) {
                j84[] j84VarArr = k84Var3.a;
                r12 = j84VarArr != null ? j84VarArr[0] : null;
            }
        }
        if (r12 != j84Var || Thread.currentThread() == (q = l84Var.q())) {
            return;
        }
        LockSupport.unpark(q);
    }
}
