// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ec4 extends zb4 implements ik3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = ez.a;
        r = unsafe.objectFieldOffset(ec4.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(ec4.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(ec4.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // ik3
    public yv3 a(long j, dcc dccVar, i23 i23Var) {
        return tg3.a.a(j, dccVar, i23Var);
    }

    @Override // ik3
    public final void b(long j, xd1 xd1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            ac4 ac4Var = new ac4(this, j2 + nanoTime, xd1Var);
            t(nanoTime, ac4Var);
            xd1Var.v(new sd1(ac4Var, (byte) 2));
        }
    }

    @Override // l23
    public final void d(i23 i23Var, Runnable runnable) {
        n(runnable);
    }

    @Override // zb4
    public final long l() {
        Unsafe unsafe;
        ec4 ec4Var;
        Unsafe unsafe2;
        Runnable runnable;
        cc4 cc4Var;
        a36 a36Var = k0e.b;
        long j = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = ez.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof fr6)) {
                        ec4Var = this;
                        if (objectVolatile == a36Var) {
                            break;
                        }
                        do {
                            unsafe2 = ez.a;
                            if (unsafe2.compareAndSwapObject(ec4Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(ec4Var, j) == objectVolatile);
                        this = ec4Var;
                    } else {
                        fr6 fr6Var = (fr6) objectVolatile;
                        Object d = fr6Var.d();
                        if (d != fr6.e) {
                            Runnable runnable2 = (Runnable) d;
                            ec4Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        fr6 c = fr6Var.c();
                        while (true) {
                            Unsafe unsafe3 = ez.a;
                            ec4Var = this;
                            if (!unsafe3.compareAndSwapObject(ec4Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(ec4Var, j) == objectVolatile) {
                                this = ec4Var;
                            }
                        }
                        this = ec4Var;
                    }
                } else {
                    ec4Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            lu luVar = ec4Var.e;
            if (((luVar == null || luVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(ec4Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof fr6) {
                        long longVolatile = unsafe2.getLongVolatile((fr6) objectVolatile2, fr6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == a36Var) {
                        return Long.MAX_VALUE;
                    }
                }
                dc4 dc4Var = (dc4) unsafe.getObjectVolatile(ec4Var, h);
                if (dc4Var != null) {
                    synchronized (dc4Var) {
                        cc4[] cc4VarArr = dc4Var.a;
                        cc4Var = cc4VarArr != null ? cc4VarArr[0] : null;
                    }
                    if (cc4Var != null) {
                        long nanoTime = cc4Var.a - System.nanoTime();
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
            sg3.w.n(runnable);
            return;
        }
        Thread q = q();
        if (Thread.currentThread() != q) {
            LockSupport.unpark(q);
        }
    }

    public final void o() {
        cc4 cc4Var;
        dc4 dc4Var = (dc4) ez.a.getObjectVolatile(this, h);
        if (dc4Var == null || dc4Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (dc4Var) {
                cc4[] cc4VarArr = dc4Var.a;
                cc4 cc4Var2 = cc4VarArr != null ? cc4VarArr[0] : null;
                if (cc4Var2 != null) {
                    cc4Var = ((nanoTime - cc4Var2.a) > 0L ? 1 : ((nanoTime - cc4Var2.a) == 0L ? 0 : -1)) >= 0 ? p(cc4Var2) : false ? dc4Var.d(0) : null;
                }
            }
        } while (cc4Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(Runnable runnable) {
        ec4 ec4Var;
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
                    ec4 ec4Var2 = this;
                    runnable2 = runnable;
                    ec4Var = ec4Var2;
                    if (unsafe4.compareAndSwapObject(ec4Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(ec4Var, j) == null) {
                        this = ec4Var;
                        runnable = runnable2;
                    }
                }
                this = ec4Var;
                runnable = runnable2;
            } else {
                ec4Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof fr6) {
                    fr6 fr6Var = (fr6) objectVolatile;
                    int a = fr6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        fr6 c = fr6Var.c();
                        do {
                            unsafe2 = ez.a;
                            if (!unsafe2.compareAndSwapObject(ec4Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(ec4Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = ec4Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == k0e.b) {
                        break;
                    }
                    fr6 fr6Var2 = new fr6(8, true);
                    fr6Var2.a((Runnable) objectVolatile);
                    fr6Var2.a(runnable2);
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(ec4Var, r, objectVolatile, fr6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(ec4Var, j) == objectVolatile);
                    this = ec4Var;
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
            dc4 dc4Var = (dc4) unsafe.getObjectVolatile(this, h);
            if (dc4Var != null && dc4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof fr6) {
                    long longVolatile = unsafe.getLongVolatile((fr6) objectVolatile, fr6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == k0e.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, cc4 cc4Var) {
        sg3.w.t(j, cc4Var);
    }

    @Override // zb4
    public void shutdown() {
        a36 a36Var;
        Unsafe unsafe;
        cc4 d;
        mac.a.set(null);
        ez.a.putIntVolatile(this, n, 1);
        a36 a36Var2 = k0e.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ez.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                a36Var = a36Var2;
                if (!(objectVolatile instanceof fr6)) {
                    if (objectVolatile == a36Var) {
                        break;
                    }
                    fr6 fr6Var = new fr6(8, true);
                    fr6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, fr6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    a36Var2 = a36Var;
                } else {
                    ((fr6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    a36Var = a36Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, a36Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        a36Var2 = a36Var;
                    }
                }
                a36Var2 = a36Var;
            }
        }
        while (l() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            dc4 dc4Var = (dc4) ez.a.getObjectVolatile(this, h);
            if (dc4Var == null) {
                return;
            }
            synchronized (dc4Var) {
                d = dc4Var.b() > 0 ? dc4Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                s(nanoTime, d);
            }
        }
    }

    public final void t(long j, cc4 cc4Var) {
        ec4 ec4Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = ez.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            ec4Var = this;
            c = 1;
        } else {
            dc4 dc4Var = (dc4) unsafe2.getObjectVolatile(this, j2);
            if (dc4Var == null) {
                dc4 dc4Var2 = new dc4();
                dc4Var2.c = j;
                while (true) {
                    unsafe = ez.a;
                    ec4Var = this;
                    if (unsafe.compareAndSwapObject(ec4Var, h, (Object) null, dc4Var2) || unsafe.getObjectVolatile(ec4Var, j2) != null) {
                        break;
                    } else {
                        this = ec4Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(ec4Var, j2);
                objectVolatile.getClass();
                dc4Var = (dc4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                ec4Var = this;
            }
            c = cc4Var.c(j, dc4Var, ec4Var);
        }
        if (c != 0) {
            if (c == 1) {
                ec4Var.s(j, cc4Var);
                return;
            } else {
                if (c != 2) {
                    qac.g("unexpected result");
                    return;
                }
                return;
            }
        }
        dc4 dc4Var3 = (dc4) unsafe2.getObjectVolatile(ec4Var, j2);
        if (dc4Var3 != null) {
            synchronized (dc4Var3) {
                cc4[] cc4VarArr = dc4Var3.a;
                r12 = cc4VarArr != null ? cc4VarArr[0] : null;
            }
        }
        if (r12 != cc4Var || Thread.currentThread() == (q = ec4Var.q())) {
            return;
        }
        LockSupport.unpark(q);
    }
}
