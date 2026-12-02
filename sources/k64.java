// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class k64 extends f64 implements cf3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = dx.a;
        r = unsafe.objectFieldOffset(k64.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(k64.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(k64.class.getDeclaredField("_isCompleted$volatile"));
    }

    public kq3 a(long j, sxb sxbVar, qy2 qy2Var) {
        return hc3.a.a(j, sxbVar, qy2Var);
    }

    @Override // cf3
    public final void b(long j, jb1 jb1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            g64 g64Var = new g64(this, j2 + nanoTime, jb1Var);
            p(nanoTime, g64Var);
            jb1Var.v(new eb1(g64Var, (byte) 2));
        }
    }

    @Override // ty2
    public final void c(qy2 qy2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // f64
    public final long h() {
        Unsafe unsafe;
        k64 k64Var;
        Unsafe unsafe2;
        Runnable runnable;
        i64 i64Var;
        yd3 yd3Var = ljd.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = dx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof eh6)) {
                        k64Var = this;
                        if (objectVolatile == yd3Var) {
                            break;
                        }
                        do {
                            unsafe2 = dx.a;
                            if (unsafe2.compareAndSwapObject(k64Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(k64Var, j) == objectVolatile);
                        this = k64Var;
                    } else {
                        eh6 eh6Var = (eh6) objectVolatile;
                        Object d = eh6Var.d();
                        if (d != eh6.e) {
                            Runnable runnable2 = (Runnable) d;
                            k64Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        eh6 c = eh6Var.c();
                        while (true) {
                            Unsafe unsafe3 = dx.a;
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
            js jsVar = k64Var.e;
            if (((jsVar == null || jsVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(k64Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof eh6) {
                        long longVolatile = unsafe2.getLongVolatile((eh6) objectVolatile2, eh6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == yd3Var) {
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

    public void j(Runnable runnable) {
        k();
        if (!l(runnable)) {
            gc3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        i64 i64Var;
        j64 j64Var = (j64) dx.a.getObjectVolatile(this, h);
        if (j64Var == null || j64Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (j64Var) {
                i64[] i64VarArr = j64Var.a;
                i64 i64Var2 = i64VarArr != null ? i64VarArr[0] : null;
                if (i64Var2 != null) {
                    i64Var = ((nanoTime - i64Var2.a) > 0L ? 1 : ((nanoTime - i64Var2.a) == 0L ? 0 : -1)) >= 0 ? l(i64Var2) : false ? j64Var.d(0) : null;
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
    public final boolean l(Runnable runnable) {
        k64 k64Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = dx.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = dx.a;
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
                if (objectVolatile instanceof eh6) {
                    eh6 eh6Var = (eh6) objectVolatile;
                    int a = eh6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        eh6 c = eh6Var.c();
                        do {
                            unsafe2 = dx.a;
                            if (!unsafe2.compareAndSwapObject(k64Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(k64Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = k64Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == ljd.b) {
                        break;
                    }
                    eh6 eh6Var2 = new eh6(8, true);
                    eh6Var2.a((Runnable) objectVolatile);
                    eh6Var2.a(runnable2);
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(k64Var, r, objectVolatile, eh6Var2)) {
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

    public abstract Thread m();

    public final boolean n() {
        js jsVar = this.e;
        if (jsVar != null ? jsVar.isEmpty() : true) {
            Unsafe unsafe = dx.a;
            j64 j64Var = (j64) unsafe.getObjectVolatile(this, h);
            if (j64Var != null && j64Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof eh6) {
                    long longVolatile = unsafe.getLongVolatile((eh6) objectVolatile, eh6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == ljd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, i64 i64Var) {
        gc3.w.p(j, i64Var);
    }

    public final void p(long j, i64 i64Var) {
        k64 k64Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = dx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            k64Var = this;
            c = 1;
        } else {
            j64 j64Var = (j64) unsafe2.getObjectVolatile(this, j2);
            if (j64Var == null) {
                j64 j64Var2 = new j64();
                j64Var2.c = j;
                while (true) {
                    unsafe = dx.a;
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
                k64Var.o(j, i64Var);
                return;
            } else {
                if (c != 2) {
                    rmb.g("unexpected result");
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
        if (r12 != i64Var || Thread.currentThread() == (m = k64Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // f64
    public void shutdown() {
        yd3 yd3Var;
        Unsafe unsafe;
        i64 d;
        hwb.a.set(null);
        dx.a.putIntVolatile(this, n, 1);
        yd3 yd3Var2 = ljd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = dx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                yd3Var = yd3Var2;
                if (!(objectVolatile instanceof eh6)) {
                    if (objectVolatile == yd3Var) {
                        break;
                    }
                    eh6 eh6Var = new eh6(8, true);
                    eh6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, eh6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    yd3Var2 = yd3Var;
                } else {
                    ((eh6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    yd3Var = yd3Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, yd3Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        yd3Var2 = yd3Var;
                    }
                }
                yd3Var2 = yd3Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            j64 j64Var = (j64) dx.a.getObjectVolatile(this, h);
            if (j64Var == null) {
                return;
            }
            synchronized (j64Var) {
                d = j64Var.b() > 0 ? j64Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
