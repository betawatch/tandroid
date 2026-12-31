// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class k64 extends f64 implements qf3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = jy.a;
        r = unsafe.objectFieldOffset(k64.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(k64.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(k64.class.getDeclaredField("_isCompleted$volatile"));
    }

    public er3 a(long j, rze rzeVar, ux2 ux2Var) {
        return cc3.a.a(j, rzeVar, ux2Var);
    }

    @Override // qf3
    public final void b(long j, xb1 xb1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            g64 g64Var = new g64(this, j2 + nanoTime, xb1Var);
            t(nanoTime, g64Var);
            xb1Var.v(new sb1(g64Var, (byte) 2));
        }
    }

    @Override // xx2
    public final void d(ux2 ux2Var, Runnable runnable) {
        n(runnable);
    }

    @Override // f64
    public final long l() {
        Unsafe unsafe;
        k64 k64Var;
        Unsafe unsafe2;
        Runnable runnable;
        i64 i64Var;
        xt2 xt2Var = rmg.b;
        long j = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = jy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof yh6)) {
                        k64Var = this;
                        if (objectVolatile == xt2Var) {
                            break;
                        }
                        do {
                            unsafe2 = jy.a;
                            if (unsafe2.compareAndSwapObject(k64Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(k64Var, j) == objectVolatile);
                        this = k64Var;
                    } else {
                        yh6 yh6Var = (yh6) objectVolatile;
                        Object d = yh6Var.d();
                        if (d != yh6.e) {
                            Runnable runnable2 = (Runnable) d;
                            k64Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        yh6 c = yh6Var.c();
                        while (true) {
                            Unsafe unsafe3 = jy.a;
                            k64Var = this;
                            if (!unsafe3.compareAndSwapObject(k64Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(k64Var, j) == objectVolatile) {
                                this = k64Var;
                            }
                        }
                        this = k64Var;
                    }
                } else {
                    k64Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            wt wtVar = k64Var.e;
            if (((wtVar == null || wtVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(k64Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof yh6) {
                        long longVolatile = unsafe2.getLongVolatile((yh6) objectVolatile2, yh6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == xt2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                j64 j64Var = (j64) unsafe.getObjectVolatile(k64Var, h);
                if (j64Var != null) {
                    synchronized (j64Var) {
                        i64[] i64VarArr = j64Var.a;
                        i64Var = i64VarArr != null ? i64VarArr[0] : null;
                    }
                    if (i64Var != null) {
                        long nanoTime = i64Var.a - System.nanoTime();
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
            bc3.w.n(runnable);
            return;
        }
        Thread q = q();
        if (Thread.currentThread() != q) {
            LockSupport.unpark(q);
        }
    }

    public final void o() {
        i64 i64Var;
        j64 j64Var = (j64) jy.a.getObjectVolatile(this, h);
        if (j64Var == null || j64Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (j64Var) {
                i64[] i64VarArr = j64Var.a;
                i64 i64Var2 = i64VarArr != null ? i64VarArr[0] : null;
                if (i64Var2 != null) {
                    i64Var = ((nanoTime - i64Var2.a) > 0L ? 1 : ((nanoTime - i64Var2.a) == 0L ? 0 : -1)) >= 0 ? p(i64Var2) : false ? j64Var.d(0) : null;
                }
            }
        } while (i64Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(Runnable runnable) {
        k64 k64Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = jy.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = jy.a;
                    k64 k64Var2 = this;
                    runnable2 = runnable;
                    k64Var = k64Var2;
                    if (unsafe4.compareAndSwapObject(k64Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(k64Var, j) == null) {
                        this = k64Var;
                        runnable = runnable2;
                    }
                }
                this = k64Var;
                runnable = runnable2;
            } else {
                k64Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof yh6) {
                    yh6 yh6Var = (yh6) objectVolatile;
                    int a = yh6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        yh6 c = yh6Var.c();
                        do {
                            unsafe2 = jy.a;
                            if (!unsafe2.compareAndSwapObject(k64Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(k64Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = k64Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == rmg.b) {
                        break;
                    }
                    yh6 yh6Var2 = new yh6(8, true);
                    yh6Var2.a((Runnable) objectVolatile);
                    yh6Var2.a(runnable2);
                    do {
                        unsafe = jy.a;
                        if (unsafe.compareAndSwapObject(k64Var, r, objectVolatile, yh6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(k64Var, j) == objectVolatile);
                    this = k64Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread q();

    public final boolean r() {
        wt wtVar = this.e;
        if (wtVar != null ? wtVar.isEmpty() : true) {
            Unsafe unsafe = jy.a;
            j64 j64Var = (j64) unsafe.getObjectVolatile(this, h);
            if (j64Var != null && j64Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof yh6) {
                    long longVolatile = unsafe.getLongVolatile((yh6) objectVolatile, yh6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == rmg.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, i64 i64Var) {
        bc3.w.t(j, i64Var);
    }

    @Override // f64
    public void shutdown() {
        xt2 xt2Var;
        Unsafe unsafe;
        i64 d;
        yxe.a.set(null);
        jy.a.putIntVolatile(this, n, 1);
        xt2 xt2Var2 = rmg.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = jy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                xt2Var = xt2Var2;
                if (!(objectVolatile instanceof yh6)) {
                    if (objectVolatile == xt2Var) {
                        break;
                    }
                    yh6 yh6Var = new yh6(8, true);
                    yh6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = jy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, yh6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    xt2Var2 = xt2Var;
                } else {
                    ((yh6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = jy.a;
                    xt2Var = xt2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, xt2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        xt2Var2 = xt2Var;
                    }
                }
                xt2Var2 = xt2Var;
            }
        }
        while (l() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            j64 j64Var = (j64) jy.a.getObjectVolatile(this, h);
            if (j64Var == null) {
                return;
            }
            synchronized (j64Var) {
                d = j64Var.b() > 0 ? j64Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                s(nanoTime, d);
            }
        }
    }

    public final void t(long j, i64 i64Var) {
        k64 k64Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = jy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            k64Var = this;
            c = 1;
        } else {
            j64 j64Var = (j64) unsafe2.getObjectVolatile(this, j2);
            if (j64Var == null) {
                j64 j64Var2 = new j64();
                j64Var2.c = j;
                while (true) {
                    unsafe = jy.a;
                    k64Var = this;
                    if (unsafe.compareAndSwapObject(k64Var, h, (Object) null, j64Var2) || unsafe.getObjectVolatile(k64Var, j2) != null) {
                        break;
                    } else {
                        this = k64Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(k64Var, j2);
                objectVolatile.getClass();
                j64Var = (j64) objectVolatile;
                unsafe2 = unsafe;
            } else {
                k64Var = this;
            }
            c = i64Var.c(j, j64Var, k64Var);
        }
        if (c != 0) {
            if (c == 1) {
                k64Var.s(j, i64Var);
                return;
            } else {
                if (c != 2) {
                    une.b("unexpected result");
                    return;
                }
                return;
            }
        }
        j64 j64Var3 = (j64) unsafe2.getObjectVolatile(k64Var, j2);
        if (j64Var3 != null) {
            synchronized (j64Var3) {
                i64[] i64VarArr = j64Var3.a;
                r12 = i64VarArr != null ? i64VarArr[0] : null;
            }
        }
        if (r12 != i64Var || Thread.currentThread() == (q = k64Var.q())) {
            return;
        }
        LockSupport.unpark(q);
    }
}
