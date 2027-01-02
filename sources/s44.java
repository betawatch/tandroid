// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class s44 extends n44 implements me3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = iy.a;
        r = unsafe.objectFieldOffset(s44.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(s44.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(s44.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // me3
    public vp3 a(long j, vze vzeVar, uw2 uw2Var) {
        return xa3.a.a(j, vzeVar, uw2Var);
    }

    @Override // me3
    public final void b(long j, rb1 rb1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            o44 o44Var = new o44(this, j2 + nanoTime, rb1Var);
            t(nanoTime, o44Var);
            rb1Var.v(new mb1(o44Var, (byte) 2));
        }
    }

    @Override // xw2
    public final void d(uw2 uw2Var, Runnable runnable) {
        n(runnable);
    }

    @Override // n44
    public final long l() {
        Unsafe unsafe;
        s44 s44Var;
        Unsafe unsafe2;
        Runnable runnable;
        q44 q44Var;
        za4 za4Var = jmg.b;
        long j = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = iy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof tf6)) {
                        s44Var = this;
                        if (objectVolatile == za4Var) {
                            break;
                        }
                        do {
                            unsafe2 = iy.a;
                            if (unsafe2.compareAndSwapObject(s44Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(s44Var, j) == objectVolatile);
                        this = s44Var;
                    } else {
                        tf6 tf6Var = (tf6) objectVolatile;
                        Object d = tf6Var.d();
                        if (d != tf6.e) {
                            Runnable runnable2 = (Runnable) d;
                            s44Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        tf6 c = tf6Var.c();
                        while (true) {
                            Unsafe unsafe3 = iy.a;
                            s44Var = this;
                            if (!unsafe3.compareAndSwapObject(s44Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(s44Var, j) == objectVolatile) {
                                this = s44Var;
                            }
                        }
                        this = s44Var;
                    }
                } else {
                    s44Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            wt wtVar = s44Var.e;
            if (((wtVar == null || wtVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(s44Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof tf6) {
                        long longVolatile = unsafe2.getLongVolatile((tf6) objectVolatile2, tf6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == za4Var) {
                        return Long.MAX_VALUE;
                    }
                }
                r44 r44Var = (r44) unsafe.getObjectVolatile(s44Var, h);
                if (r44Var != null) {
                    synchronized (r44Var) {
                        q44[] q44VarArr = r44Var.a;
                        q44Var = q44VarArr != null ? q44VarArr[0] : null;
                    }
                    if (q44Var != null) {
                        long nanoTime = q44Var.a - System.nanoTime();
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
            wa3.w.n(runnable);
            return;
        }
        Thread q = q();
        if (Thread.currentThread() != q) {
            LockSupport.unpark(q);
        }
    }

    public final void o() {
        q44 q44Var;
        r44 r44Var = (r44) iy.a.getObjectVolatile(this, h);
        if (r44Var == null || r44Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (r44Var) {
                q44[] q44VarArr = r44Var.a;
                q44 q44Var2 = q44VarArr != null ? q44VarArr[0] : null;
                if (q44Var2 != null) {
                    q44Var = ((nanoTime - q44Var2.a) > 0L ? 1 : ((nanoTime - q44Var2.a) == 0L ? 0 : -1)) >= 0 ? p(q44Var2) : false ? r44Var.d(0) : null;
                }
            }
        } while (q44Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(Runnable runnable) {
        s44 s44Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = iy.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = iy.a;
                    s44 s44Var2 = this;
                    runnable2 = runnable;
                    s44Var = s44Var2;
                    if (unsafe4.compareAndSwapObject(s44Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(s44Var, j) == null) {
                        this = s44Var;
                        runnable = runnable2;
                    }
                }
                this = s44Var;
                runnable = runnable2;
            } else {
                s44Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof tf6) {
                    tf6 tf6Var = (tf6) objectVolatile;
                    int a = tf6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        tf6 c = tf6Var.c();
                        do {
                            unsafe2 = iy.a;
                            if (!unsafe2.compareAndSwapObject(s44Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(s44Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = s44Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == jmg.b) {
                        break;
                    }
                    tf6 tf6Var2 = new tf6(8, true);
                    tf6Var2.a((Runnable) objectVolatile);
                    tf6Var2.a(runnable2);
                    do {
                        unsafe = iy.a;
                        if (unsafe.compareAndSwapObject(s44Var, r, objectVolatile, tf6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(s44Var, j) == objectVolatile);
                    this = s44Var;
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
            Unsafe unsafe = iy.a;
            r44 r44Var = (r44) unsafe.getObjectVolatile(this, h);
            if (r44Var != null && r44Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof tf6) {
                    long longVolatile = unsafe.getLongVolatile((tf6) objectVolatile, tf6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == jmg.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, q44 q44Var) {
        wa3.w.t(j, q44Var);
    }

    @Override // n44
    public void shutdown() {
        za4 za4Var;
        Unsafe unsafe;
        q44 d;
        cye.a.set(null);
        iy.a.putIntVolatile(this, n, 1);
        za4 za4Var2 = jmg.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = iy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                za4Var = za4Var2;
                if (!(objectVolatile instanceof tf6)) {
                    if (objectVolatile == za4Var) {
                        break;
                    }
                    tf6 tf6Var = new tf6(8, true);
                    tf6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = iy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, tf6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    za4Var2 = za4Var;
                } else {
                    ((tf6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = iy.a;
                    za4Var = za4Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, za4Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        za4Var2 = za4Var;
                    }
                }
                za4Var2 = za4Var;
            }
        }
        while (l() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            r44 r44Var = (r44) iy.a.getObjectVolatile(this, h);
            if (r44Var == null) {
                return;
            }
            synchronized (r44Var) {
                d = r44Var.b() > 0 ? r44Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                s(nanoTime, d);
            }
        }
    }

    public final void t(long j, q44 q44Var) {
        s44 s44Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = iy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            s44Var = this;
            c = 1;
        } else {
            r44 r44Var = (r44) unsafe2.getObjectVolatile(this, j2);
            if (r44Var == null) {
                r44 r44Var2 = new r44();
                r44Var2.c = j;
                while (true) {
                    unsafe = iy.a;
                    s44Var = this;
                    if (unsafe.compareAndSwapObject(s44Var, h, (Object) null, r44Var2) || unsafe.getObjectVolatile(s44Var, j2) != null) {
                        break;
                    } else {
                        this = s44Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(s44Var, j2);
                objectVolatile.getClass();
                r44Var = (r44) objectVolatile;
                unsafe2 = unsafe;
            } else {
                s44Var = this;
            }
            c = q44Var.c(j, r44Var, s44Var);
        }
        if (c != 0) {
            if (c == 1) {
                s44Var.s(j, q44Var);
                return;
            } else {
                if (c != 2) {
                    fce.b("unexpected result");
                    return;
                }
                return;
            }
        }
        r44 r44Var3 = (r44) unsafe2.getObjectVolatile(s44Var, j2);
        if (r44Var3 != null) {
            synchronized (r44Var3) {
                q44[] q44VarArr = r44Var3.a;
                r12 = q44VarArr != null ? q44VarArr[0] : null;
            }
        }
        if (r12 != q44Var || Thread.currentThread() == (q = s44Var.q())) {
            return;
        }
        LockSupport.unpark(q);
    }
}
