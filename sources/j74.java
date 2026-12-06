// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class j74 extends e74 implements bg3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = wx.a;
        r = unsafe.objectFieldOffset(j74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(j74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(j74.class.getDeclaredField("_isCompleted$volatile"));
    }

    public lr3 a(long j, h0c h0cVar, oz2 oz2Var) {
        return gd3.a.a(j, h0cVar, oz2Var);
    }

    @Override // bg3
    public final void b(long j, bc1 bc1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            f74 f74Var = new f74(this, j2 + nanoTime, bc1Var);
            p(nanoTime, f74Var);
            bc1Var.v(new wb1(f74Var, (byte) 2));
        }
    }

    @Override // rz2
    public final void c(oz2 oz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // e74
    public final long h() {
        Unsafe unsafe;
        j74 j74Var;
        Unsafe unsafe2;
        Runnable runnable;
        h74 h74Var;
        xu5 xu5Var = fmd.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = wx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof pi6)) {
                        j74Var = this;
                        if (objectVolatile == xu5Var) {
                            break;
                        }
                        do {
                            unsafe2 = wx.a;
                            if (unsafe2.compareAndSwapObject(j74Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(j74Var, j) == objectVolatile);
                        this = j74Var;
                    } else {
                        pi6 pi6Var = (pi6) objectVolatile;
                        Object d = pi6Var.d();
                        if (d != pi6.e) {
                            Runnable runnable2 = (Runnable) d;
                            j74Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        pi6 c = pi6Var.c();
                        while (true) {
                            Unsafe unsafe3 = wx.a;
                            j74Var = this;
                            if (!unsafe3.compareAndSwapObject(j74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(j74Var, j) == objectVolatile) {
                                this = j74Var;
                            }
                        }
                        this = j74Var;
                    }
                } else {
                    j74Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ct ctVar = j74Var.e;
            if (((ctVar == null || ctVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(j74Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof pi6) {
                        long longVolatile = unsafe2.getLongVolatile((pi6) objectVolatile2, pi6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == xu5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                i74 i74Var = (i74) unsafe.getObjectVolatile(j74Var, h);
                if (i74Var != null) {
                    synchronized (i74Var) {
                        h74[] h74VarArr = i74Var.a;
                        h74Var = h74VarArr != null ? h74VarArr[0] : null;
                    }
                    if (h74Var != null) {
                        long nanoTime = h74Var.a - System.nanoTime();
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
            fd3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        h74 h74Var;
        i74 i74Var = (i74) wx.a.getObjectVolatile(this, h);
        if (i74Var == null || i74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (i74Var) {
                h74[] h74VarArr = i74Var.a;
                h74 h74Var2 = h74VarArr != null ? h74VarArr[0] : null;
                if (h74Var2 != null) {
                    h74Var = ((nanoTime - h74Var2.a) > 0L ? 1 : ((nanoTime - h74Var2.a) == 0L ? 0 : -1)) >= 0 ? l(h74Var2) : false ? i74Var.d(0) : null;
                }
            }
        } while (h74Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        j74 j74Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = wx.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = wx.a;
                    j74 j74Var2 = this;
                    runnable2 = runnable;
                    j74Var = j74Var2;
                    if (unsafe4.compareAndSwapObject(j74Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(j74Var, j) == null) {
                        this = j74Var;
                        runnable = runnable2;
                    }
                }
                this = j74Var;
                runnable = runnable2;
            } else {
                j74Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof pi6) {
                    pi6 pi6Var = (pi6) objectVolatile;
                    int a = pi6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        pi6 c = pi6Var.c();
                        do {
                            unsafe2 = wx.a;
                            if (!unsafe2.compareAndSwapObject(j74Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(j74Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = j74Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == fmd.b) {
                        break;
                    }
                    pi6 pi6Var2 = new pi6(8, true);
                    pi6Var2.a((Runnable) objectVolatile);
                    pi6Var2.a(runnable2);
                    do {
                        unsafe = wx.a;
                        if (unsafe.compareAndSwapObject(j74Var, r, objectVolatile, pi6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(j74Var, j) == objectVolatile);
                    this = j74Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread m();

    public final boolean n() {
        ct ctVar = this.e;
        if (ctVar != null ? ctVar.isEmpty() : true) {
            Unsafe unsafe = wx.a;
            i74 i74Var = (i74) unsafe.getObjectVolatile(this, h);
            if (i74Var != null && i74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof pi6) {
                    long longVolatile = unsafe.getLongVolatile((pi6) objectVolatile, pi6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == fmd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, h74 h74Var) {
        fd3.w.p(j, h74Var);
    }

    public final void p(long j, h74 h74Var) {
        j74 j74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = wx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            j74Var = this;
            c = 1;
        } else {
            i74 i74Var = (i74) unsafe2.getObjectVolatile(this, j2);
            if (i74Var == null) {
                i74 i74Var2 = new i74();
                i74Var2.c = j;
                while (true) {
                    unsafe = wx.a;
                    j74Var = this;
                    if (unsafe.compareAndSwapObject(j74Var, h, (Object) null, i74Var2) || unsafe.getObjectVolatile(j74Var, j2) != null) {
                        break;
                    } else {
                        this = j74Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(j74Var, j2);
                objectVolatile.getClass();
                i74Var = (i74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                j74Var = this;
            }
            c = h74Var.c(j, i74Var, j74Var);
        }
        if (c != 0) {
            if (c == 1) {
                j74Var.o(j, h74Var);
                return;
            } else {
                if (c != 2) {
                    fpb.c("unexpected result");
                    return;
                }
                return;
            }
        }
        i74 i74Var3 = (i74) unsafe2.getObjectVolatile(j74Var, j2);
        if (i74Var3 != null) {
            synchronized (i74Var3) {
                h74[] h74VarArr = i74Var3.a;
                r12 = h74VarArr != null ? h74VarArr[0] : null;
            }
        }
        if (r12 != h74Var || Thread.currentThread() == (m = j74Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // e74
    public void shutdown() {
        xu5 xu5Var;
        Unsafe unsafe;
        h74 d;
        xyb.a.set(null);
        wx.a.putIntVolatile(this, n, 1);
        xu5 xu5Var2 = fmd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = wx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                xu5Var = xu5Var2;
                if (!(objectVolatile instanceof pi6)) {
                    if (objectVolatile == xu5Var) {
                        break;
                    }
                    pi6 pi6Var = new pi6(8, true);
                    pi6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = wx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, pi6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    xu5Var2 = xu5Var;
                } else {
                    ((pi6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = wx.a;
                    xu5Var = xu5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, xu5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        xu5Var2 = xu5Var;
                    }
                }
                xu5Var2 = xu5Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            i74 i74Var = (i74) wx.a.getObjectVolatile(this, h);
            if (i74Var == null) {
                return;
            }
            synchronized (i74Var) {
                d = i74Var.b() > 0 ? i74Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
