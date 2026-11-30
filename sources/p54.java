// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class p54 extends k54 implements he3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = ex.a;
        r = unsafe.objectFieldOffset(p54.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(p54.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(p54.class.getDeclaredField("_isCompleted$volatile"));
    }

    public rp3 a(long j, kwb kwbVar, xx2 xx2Var) {
        return nb3.a.a(j, kwbVar, xx2Var);
    }

    @Override // he3
    public final void b(long j, xa1 xa1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            l54 l54Var = new l54(this, j2 + nanoTime, xa1Var);
            p(nanoTime, l54Var);
            xa1Var.v(new sa1(l54Var, (byte) 2));
        }
    }

    @Override // ay2
    public final void c(xx2 xx2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // k54
    public final long h() {
        Unsafe unsafe;
        p54 p54Var;
        Unsafe unsafe2;
        Runnable runnable;
        n54 n54Var;
        sy5 sy5Var = hid.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = ex.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof hg6)) {
                        p54Var = this;
                        if (objectVolatile == sy5Var) {
                            break;
                        }
                        do {
                            unsafe2 = ex.a;
                            if (unsafe2.compareAndSwapObject(p54Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(p54Var, j) == objectVolatile);
                        this = p54Var;
                    } else {
                        hg6 hg6Var = (hg6) objectVolatile;
                        Object d = hg6Var.d();
                        if (d != hg6.e) {
                            Runnable runnable2 = (Runnable) d;
                            p54Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        hg6 c = hg6Var.c();
                        while (true) {
                            Unsafe unsafe3 = ex.a;
                            p54Var = this;
                            if (!unsafe3.compareAndSwapObject(p54Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(p54Var, j) == objectVolatile) {
                                this = p54Var;
                            }
                        }
                        this = p54Var;
                    }
                } else {
                    p54Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ks ksVar = p54Var.e;
            if (((ksVar == null || ksVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(p54Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof hg6) {
                        long longVolatile = unsafe2.getLongVolatile((hg6) objectVolatile2, hg6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == sy5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                o54 o54Var = (o54) unsafe.getObjectVolatile(p54Var, h);
                if (o54Var != null) {
                    synchronized (o54Var) {
                        n54[] n54VarArr = o54Var.a;
                        n54Var = n54VarArr != null ? n54VarArr[0] : null;
                    }
                    if (n54Var != null) {
                        long nanoTime = n54Var.a - System.nanoTime();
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
            mb3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        n54 n54Var;
        o54 o54Var = (o54) ex.a.getObjectVolatile(this, h);
        if (o54Var == null || o54Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (o54Var) {
                n54[] n54VarArr = o54Var.a;
                n54 n54Var2 = n54VarArr != null ? n54VarArr[0] : null;
                if (n54Var2 != null) {
                    n54Var = ((nanoTime - n54Var2.a) > 0L ? 1 : ((nanoTime - n54Var2.a) == 0L ? 0 : -1)) >= 0 ? l(n54Var2) : false ? o54Var.d(0) : null;
                }
            }
        } while (n54Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        p54 p54Var;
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
                    p54 p54Var2 = this;
                    runnable2 = runnable;
                    p54Var = p54Var2;
                    if (unsafe4.compareAndSwapObject(p54Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(p54Var, j) == null) {
                        this = p54Var;
                        runnable = runnable2;
                    }
                }
                this = p54Var;
                runnable = runnable2;
            } else {
                p54Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof hg6) {
                    hg6 hg6Var = (hg6) objectVolatile;
                    int a = hg6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        hg6 c = hg6Var.c();
                        do {
                            unsafe2 = ex.a;
                            if (!unsafe2.compareAndSwapObject(p54Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(p54Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = p54Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == hid.b) {
                        break;
                    }
                    hg6 hg6Var2 = new hg6(8, true);
                    hg6Var2.a((Runnable) objectVolatile);
                    hg6Var2.a(runnable2);
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(p54Var, r, objectVolatile, hg6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(p54Var, j) == objectVolatile);
                    this = p54Var;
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
            o54 o54Var = (o54) unsafe.getObjectVolatile(this, h);
            if (o54Var != null && o54Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof hg6) {
                    long longVolatile = unsafe.getLongVolatile((hg6) objectVolatile, hg6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == hid.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, n54 n54Var) {
        mb3.w.p(j, n54Var);
    }

    public final void p(long j, n54 n54Var) {
        p54 p54Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = ex.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            p54Var = this;
            c = 1;
        } else {
            o54 o54Var = (o54) unsafe2.getObjectVolatile(this, j2);
            if (o54Var == null) {
                o54 o54Var2 = new o54();
                o54Var2.c = j;
                while (true) {
                    unsafe = ex.a;
                    p54Var = this;
                    if (unsafe.compareAndSwapObject(p54Var, h, (Object) null, o54Var2) || unsafe.getObjectVolatile(p54Var, j2) != null) {
                        break;
                    } else {
                        this = p54Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(p54Var, j2);
                objectVolatile.getClass();
                o54Var = (o54) objectVolatile;
                unsafe2 = unsafe;
            } else {
                p54Var = this;
            }
            c = n54Var.c(j, o54Var, p54Var);
        }
        if (c != 0) {
            if (c == 1) {
                p54Var.o(j, n54Var);
                return;
            } else {
                if (c != 2) {
                    llb.g("unexpected result");
                    return;
                }
                return;
            }
        }
        o54 o54Var3 = (o54) unsafe2.getObjectVolatile(p54Var, j2);
        if (o54Var3 != null) {
            synchronized (o54Var3) {
                n54[] n54VarArr = o54Var3.a;
                r12 = n54VarArr != null ? n54VarArr[0] : null;
            }
        }
        if (r12 != n54Var || Thread.currentThread() == (m = p54Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // k54
    public void shutdown() {
        sy5 sy5Var;
        Unsafe unsafe;
        n54 d;
        avb.a.set(null);
        ex.a.putIntVolatile(this, n, 1);
        sy5 sy5Var2 = hid.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ex.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                sy5Var = sy5Var2;
                if (!(objectVolatile instanceof hg6)) {
                    if (objectVolatile == sy5Var) {
                        break;
                    }
                    hg6 hg6Var = new hg6(8, true);
                    hg6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, hg6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    sy5Var2 = sy5Var;
                } else {
                    ((hg6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    sy5Var = sy5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, sy5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        sy5Var2 = sy5Var;
                    }
                }
                sy5Var2 = sy5Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            o54 o54Var = (o54) ex.a.getObjectVolatile(this, h);
            if (o54Var == null) {
                return;
            }
            synchronized (o54Var) {
                d = o54Var.b() > 0 ? o54Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
