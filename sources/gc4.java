// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class gc4 extends bc4 implements kk3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = ez.a;
        r = unsafe.objectFieldOffset(gc4.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(gc4.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(gc4.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // kk3
    public aw3 a(long j, ndc ndcVar, k23 k23Var) {
        return vg3.a.a(j, ndcVar, k23Var);
    }

    @Override // kk3
    public final void b(long j, zd1 zd1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            cc4 cc4Var = new cc4(this, j2 + nanoTime, zd1Var);
            t(nanoTime, cc4Var);
            zd1Var.v(new ud1(cc4Var, (byte) 2));
        }
    }

    @Override // n23
    public final void d(k23 k23Var, Runnable runnable) {
        n(runnable);
    }

    @Override // bc4
    public final long l() {
        Unsafe unsafe;
        gc4 gc4Var;
        Unsafe unsafe2;
        Runnable runnable;
        ec4 ec4Var;
        e36 e36Var = q1e.b;
        long j = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = ez.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof ir6)) {
                        gc4Var = this;
                        if (objectVolatile == e36Var) {
                            break;
                        }
                        do {
                            unsafe2 = ez.a;
                            if (unsafe2.compareAndSwapObject(gc4Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(gc4Var, j) == objectVolatile);
                        this = gc4Var;
                    } else {
                        ir6 ir6Var = (ir6) objectVolatile;
                        Object d = ir6Var.d();
                        if (d != ir6.e) {
                            Runnable runnable2 = (Runnable) d;
                            gc4Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        ir6 c = ir6Var.c();
                        while (true) {
                            Unsafe unsafe3 = ez.a;
                            gc4Var = this;
                            if (!unsafe3.compareAndSwapObject(gc4Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(gc4Var, j) == objectVolatile) {
                                this = gc4Var;
                            }
                        }
                        this = gc4Var;
                    }
                } else {
                    gc4Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            lu luVar = gc4Var.e;
            if (((luVar == null || luVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(gc4Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof ir6) {
                        long longVolatile = unsafe2.getLongVolatile((ir6) objectVolatile2, ir6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == e36Var) {
                        return Long.MAX_VALUE;
                    }
                }
                fc4 fc4Var = (fc4) unsafe.getObjectVolatile(gc4Var, h);
                if (fc4Var != null) {
                    synchronized (fc4Var) {
                        ec4[] ec4VarArr = fc4Var.a;
                        ec4Var = ec4VarArr != null ? ec4VarArr[0] : null;
                    }
                    if (ec4Var != null) {
                        long nanoTime = ec4Var.a - System.nanoTime();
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
            ug3.w.n(runnable);
            return;
        }
        Thread q = q();
        if (Thread.currentThread() != q) {
            LockSupport.unpark(q);
        }
    }

    public final void o() {
        ec4 ec4Var;
        fc4 fc4Var = (fc4) ez.a.getObjectVolatile(this, h);
        if (fc4Var == null || fc4Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (fc4Var) {
                ec4[] ec4VarArr = fc4Var.a;
                ec4 ec4Var2 = ec4VarArr != null ? ec4VarArr[0] : null;
                if (ec4Var2 != null) {
                    ec4Var = ((nanoTime - ec4Var2.a) > 0L ? 1 : ((nanoTime - ec4Var2.a) == 0L ? 0 : -1)) >= 0 ? p(ec4Var2) : false ? fc4Var.d(0) : null;
                }
            }
        } while (ec4Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(Runnable runnable) {
        gc4 gc4Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = ez.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = ez.a;
                    gc4 gc4Var2 = this;
                    runnable2 = runnable;
                    gc4Var = gc4Var2;
                    if (unsafe4.compareAndSwapObject(gc4Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(gc4Var, j) == null) {
                        this = gc4Var;
                        runnable = runnable2;
                    }
                }
                this = gc4Var;
                runnable = runnable2;
            } else {
                gc4Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof ir6) {
                    ir6 ir6Var = (ir6) objectVolatile;
                    int a = ir6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        ir6 c = ir6Var.c();
                        do {
                            unsafe2 = ez.a;
                            if (!unsafe2.compareAndSwapObject(gc4Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(gc4Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = gc4Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == q1e.b) {
                        break;
                    }
                    ir6 ir6Var2 = new ir6(8, true);
                    ir6Var2.a((Runnable) objectVolatile);
                    ir6Var2.a(runnable2);
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(gc4Var, r, objectVolatile, ir6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(gc4Var, j) == objectVolatile);
                    this = gc4Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread q();

    public final boolean r() {
        lu luVar = this.e;
        if (luVar != null ? luVar.isEmpty() : true) {
            Unsafe unsafe = ez.a;
            fc4 fc4Var = (fc4) unsafe.getObjectVolatile(this, h);
            if (fc4Var != null && fc4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof ir6) {
                    long longVolatile = unsafe.getLongVolatile((ir6) objectVolatile, ir6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == q1e.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, ec4 ec4Var) {
        ug3.w.t(j, ec4Var);
    }

    @Override // bc4
    public void shutdown() {
        e36 e36Var;
        Unsafe unsafe;
        ec4 d;
        vbc.a.set(null);
        ez.a.putIntVolatile(this, n, 1);
        e36 e36Var2 = q1e.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ez.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                e36Var = e36Var2;
                if (!(objectVolatile instanceof ir6)) {
                    if (objectVolatile == e36Var) {
                        break;
                    }
                    ir6 ir6Var = new ir6(8, true);
                    ir6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, ir6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    e36Var2 = e36Var;
                } else {
                    ((ir6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    e36Var = e36Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, e36Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        e36Var2 = e36Var;
                    }
                }
                e36Var2 = e36Var;
            }
        }
        while (l() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            fc4 fc4Var = (fc4) ez.a.getObjectVolatile(this, h);
            if (fc4Var == null) {
                return;
            }
            synchronized (fc4Var) {
                d = fc4Var.b() > 0 ? fc4Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                s(nanoTime, d);
            }
        }
    }

    public final void t(long j, ec4 ec4Var) {
        gc4 gc4Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = ez.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            gc4Var = this;
            c = 1;
        } else {
            fc4 fc4Var = (fc4) unsafe2.getObjectVolatile(this, j2);
            if (fc4Var == null) {
                fc4 fc4Var2 = new fc4();
                fc4Var2.c = j;
                while (true) {
                    unsafe = ez.a;
                    gc4Var = this;
                    if (unsafe.compareAndSwapObject(gc4Var, h, (Object) null, fc4Var2) || unsafe.getObjectVolatile(gc4Var, j2) != null) {
                        break;
                    } else {
                        this = gc4Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(gc4Var, j2);
                objectVolatile.getClass();
                fc4Var = (fc4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                gc4Var = this;
            }
            c = ec4Var.c(j, fc4Var, gc4Var);
        }
        if (c != 0) {
            if (c == 1) {
                gc4Var.s(j, ec4Var);
                return;
            } else {
                if (c != 2) {
                    w5c.h("unexpected result");
                    return;
                }
                return;
            }
        }
        fc4 fc4Var3 = (fc4) unsafe2.getObjectVolatile(gc4Var, j2);
        if (fc4Var3 != null) {
            synchronized (fc4Var3) {
                ec4[] ec4VarArr = fc4Var3.a;
                r12 = ec4VarArr != null ? ec4VarArr[0] : null;
            }
        }
        if (r12 != ec4Var || Thread.currentThread() == (q = gc4Var.q())) {
            return;
        }
        LockSupport.unpark(q);
    }
}
