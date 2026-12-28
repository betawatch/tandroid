// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class k84 extends f84 implements gh3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = ny.a;
        r = unsafe.objectFieldOffset(k84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(k84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(k84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // gh3
    public ts3 a(long j, tne tneVar, hz2 hz2Var) {
        return qd3.a.a(j, tneVar, hz2Var);
    }

    @Override // gh3
    public final void b(long j, lc1 lc1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            g84 g84Var = new g84(this, j2 + nanoTime, lc1Var);
            t(nanoTime, g84Var);
            lc1Var.v(new gc1(g84Var, (byte) 2));
        }
    }

    @Override // kz2
    public final void d(hz2 hz2Var, Runnable runnable) {
        n(runnable);
    }

    @Override // f84
    public final long l() {
        Unsafe unsafe;
        k84 k84Var;
        Unsafe unsafe2;
        Runnable runnable;
        i84 i84Var;
        lv2 lv2Var = qbg.b;
        long j = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = ny.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof uk6)) {
                        k84Var = this;
                        if (objectVolatile == lv2Var) {
                            break;
                        }
                        do {
                            unsafe2 = ny.a;
                            if (unsafe2.compareAndSwapObject(k84Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(k84Var, j) == objectVolatile);
                        this = k84Var;
                    } else {
                        uk6 uk6Var = (uk6) objectVolatile;
                        Object d = uk6Var.d();
                        if (d != uk6.e) {
                            Runnable runnable2 = (Runnable) d;
                            k84Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        uk6 c = uk6Var.c();
                        while (true) {
                            Unsafe unsafe3 = ny.a;
                            k84Var = this;
                            if (!unsafe3.compareAndSwapObject(k84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(k84Var, j) == objectVolatile) {
                                this = k84Var;
                            }
                        }
                        this = k84Var;
                    }
                } else {
                    k84Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            vt vtVar = k84Var.e;
            if (((vtVar == null || vtVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(k84Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof uk6) {
                        long longVolatile = unsafe2.getLongVolatile((uk6) objectVolatile2, uk6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == lv2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                j84 j84Var = (j84) unsafe.getObjectVolatile(k84Var, h);
                if (j84Var != null) {
                    synchronized (j84Var) {
                        i84[] i84VarArr = j84Var.a;
                        i84Var = i84VarArr != null ? i84VarArr[0] : null;
                    }
                    if (i84Var != null) {
                        long nanoTime = i84Var.a - System.nanoTime();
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
            pd3.w.n(runnable);
            return;
        }
        Thread q = q();
        if (Thread.currentThread() != q) {
            LockSupport.unpark(q);
        }
    }

    public final void o() {
        i84 i84Var;
        j84 j84Var = (j84) ny.a.getObjectVolatile(this, h);
        if (j84Var == null || j84Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (j84Var) {
                i84[] i84VarArr = j84Var.a;
                i84 i84Var2 = i84VarArr != null ? i84VarArr[0] : null;
                if (i84Var2 != null) {
                    i84Var = ((nanoTime - i84Var2.a) > 0L ? 1 : ((nanoTime - i84Var2.a) == 0L ? 0 : -1)) >= 0 ? p(i84Var2) : false ? j84Var.d(0) : null;
                }
            }
        } while (i84Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(Runnable runnable) {
        k84 k84Var;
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
                    k84 k84Var2 = this;
                    runnable2 = runnable;
                    k84Var = k84Var2;
                    if (unsafe4.compareAndSwapObject(k84Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(k84Var, j) == null) {
                        this = k84Var;
                        runnable = runnable2;
                    }
                }
                this = k84Var;
                runnable = runnable2;
            } else {
                k84Var = this;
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
                            unsafe2 = ny.a;
                            if (!unsafe2.compareAndSwapObject(k84Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(k84Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = k84Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == qbg.b) {
                        break;
                    }
                    uk6 uk6Var2 = new uk6(8, true);
                    uk6Var2.a((Runnable) objectVolatile);
                    uk6Var2.a(runnable2);
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(k84Var, r, objectVolatile, uk6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(k84Var, j) == objectVolatile);
                    this = k84Var;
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
            j84 j84Var = (j84) unsafe.getObjectVolatile(this, h);
            if (j84Var != null && j84Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof uk6) {
                    long longVolatile = unsafe.getLongVolatile((uk6) objectVolatile, uk6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == qbg.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, i84 i84Var) {
        pd3.w.t(j, i84Var);
    }

    @Override // f84
    public void shutdown() {
        lv2 lv2Var;
        Unsafe unsafe;
        i84 d;
        eme.a.set(null);
        ny.a.putIntVolatile(this, n, 1);
        lv2 lv2Var2 = qbg.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ny.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                lv2Var = lv2Var2;
                if (!(objectVolatile instanceof uk6)) {
                    if (objectVolatile == lv2Var) {
                        break;
                    }
                    uk6 uk6Var = new uk6(8, true);
                    uk6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, uk6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    lv2Var2 = lv2Var;
                } else {
                    ((uk6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    lv2Var = lv2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, lv2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        lv2Var2 = lv2Var;
                    }
                }
                lv2Var2 = lv2Var;
            }
        }
        while (l() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            j84 j84Var = (j84) ny.a.getObjectVolatile(this, h);
            if (j84Var == null) {
                return;
            }
            synchronized (j84Var) {
                d = j84Var.b() > 0 ? j84Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                s(nanoTime, d);
            }
        }
    }

    public final void t(long j, i84 i84Var) {
        k84 k84Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = ny.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            k84Var = this;
            c = 1;
        } else {
            j84 j84Var = (j84) unsafe2.getObjectVolatile(this, j2);
            if (j84Var == null) {
                j84 j84Var2 = new j84();
                j84Var2.c = j;
                while (true) {
                    unsafe = ny.a;
                    k84Var = this;
                    if (unsafe.compareAndSwapObject(k84Var, h, (Object) null, j84Var2) || unsafe.getObjectVolatile(k84Var, j2) != null) {
                        break;
                    } else {
                        this = k84Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(k84Var, j2);
                objectVolatile.getClass();
                j84Var = (j84) objectVolatile;
                unsafe2 = unsafe;
            } else {
                k84Var = this;
            }
            c = i84Var.c(j, j84Var, k84Var);
        }
        if (c != 0) {
            if (c == 1) {
                k84Var.s(j, i84Var);
                return;
            } else {
                if (c != 2) {
                    vce.b("unexpected result");
                    return;
                }
                return;
            }
        }
        j84 j84Var3 = (j84) unsafe2.getObjectVolatile(k84Var, j2);
        if (j84Var3 != null) {
            synchronized (j84Var3) {
                i84[] i84VarArr = j84Var3.a;
                r12 = i84VarArr != null ? i84VarArr[0] : null;
            }
        }
        if (r12 != i84Var || Thread.currentThread() == (q = k84Var.q())) {
            return;
        }
        LockSupport.unpark(q);
    }
}
