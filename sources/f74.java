// default package

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class f74 extends a74 implements vf3 {
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ int s = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = rx.a;
        r = unsafe.objectFieldOffset(f74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(f74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(f74.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // vf3
    public gr3 a(long j, a0c a0cVar, jz2 jz2Var) {
        return ad3.a.a(j, a0cVar, jz2Var);
    }

    @Override // vf3
    public final void b(long j, wb1 wb1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            b74 b74Var = new b74(this, j2 + nanoTime, wb1Var);
            p(nanoTime, b74Var);
            wb1Var.v(new rb1(b74Var, (byte) 2));
        }
    }

    @Override // mz2
    public final void c(jz2 jz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override // a74
    public final long h() {
        Unsafe unsafe;
        f74 f74Var;
        Unsafe unsafe2;
        Runnable runnable;
        d74 d74Var;
        ct8 ct8Var = amd.b;
        long j = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = rx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile != null) {
                    if (!(objectVolatile instanceof ki6)) {
                        f74Var = this;
                        if (objectVolatile == ct8Var) {
                            break;
                        }
                        do {
                            unsafe2 = rx.a;
                            if (unsafe2.compareAndSwapObject(f74Var, r, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(f74Var, j) == objectVolatile);
                        this = f74Var;
                    } else {
                        ki6 ki6Var = (ki6) objectVolatile;
                        Object d = ki6Var.d();
                        if (d != ki6.e) {
                            Runnable runnable2 = (Runnable) d;
                            f74Var = this;
                            runnable = runnable2;
                            unsafe2 = unsafe;
                            break;
                        }
                        ki6 c = ki6Var.c();
                        while (true) {
                            Unsafe unsafe3 = rx.a;
                            f74Var = this;
                            if (!unsafe3.compareAndSwapObject(f74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(f74Var, j) == objectVolatile) {
                                this = f74Var;
                            }
                        }
                        this = f74Var;
                    }
                } else {
                    f74Var = this;
                    break;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            xs xsVar = f74Var.e;
            if (((xsVar == null || xsVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(f74Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof ki6) {
                        long longVolatile = unsafe2.getLongVolatile((ki6) objectVolatile2, ki6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == ct8Var) {
                        return Long.MAX_VALUE;
                    }
                }
                e74 e74Var = (e74) unsafe.getObjectVolatile(f74Var, h);
                if (e74Var != null) {
                    synchronized (e74Var) {
                        d74[] d74VarArr = e74Var.a;
                        d74Var = d74VarArr != null ? d74VarArr[0] : null;
                    }
                    if (d74Var != null) {
                        long nanoTime = d74Var.a - System.nanoTime();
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
            zc3.w.j(runnable);
            return;
        }
        Thread m = m();
        if (Thread.currentThread() != m) {
            LockSupport.unpark(m);
        }
    }

    public final void k() {
        d74 d74Var;
        e74 e74Var = (e74) rx.a.getObjectVolatile(this, h);
        if (e74Var == null || e74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (e74Var) {
                d74[] d74VarArr = e74Var.a;
                d74 d74Var2 = d74VarArr != null ? d74VarArr[0] : null;
                if (d74Var2 != null) {
                    d74Var = ((nanoTime - d74Var2.a) > 0L ? 1 : ((nanoTime - d74Var2.a) == 0L ? 0 : -1)) >= 0 ? l(d74Var2) : false ? e74Var.d(0) : null;
                }
            }
        } while (d74Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0075, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(Runnable runnable) {
        f74 f74Var;
        Runnable runnable2;
        Unsafe unsafe;
        Unsafe unsafe2;
        loop0: while (true) {
            Unsafe unsafe3 = rx.a;
            long j = r;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (unsafe3.getIntVolatile(this, n) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe4 = rx.a;
                    f74 f74Var2 = this;
                    runnable2 = runnable;
                    f74Var = f74Var2;
                    if (unsafe4.compareAndSwapObject(f74Var2, r, (Object) null, runnable2)) {
                        break loop0;
                    }
                    if (unsafe4.getObjectVolatile(f74Var, j) == null) {
                        this = f74Var;
                        runnable = runnable2;
                    }
                }
                this = f74Var;
                runnable = runnable2;
            } else {
                f74Var = this;
                runnable2 = runnable;
                if (objectVolatile instanceof ki6) {
                    ki6 ki6Var = (ki6) objectVolatile;
                    int a = ki6Var.a(runnable2);
                    if (a == 0) {
                        break;
                    }
                    if (a == 1) {
                        ki6 c = ki6Var.c();
                        do {
                            unsafe2 = rx.a;
                            if (!unsafe2.compareAndSwapObject(f74Var, r, objectVolatile, c)) {
                            }
                        } while (unsafe2.getObjectVolatile(f74Var, j) == objectVolatile);
                    } else if (a == 2) {
                        break;
                    }
                    this = f74Var;
                    runnable = runnable2;
                } else {
                    if (objectVolatile == amd.b) {
                        break;
                    }
                    ki6 ki6Var2 = new ki6(8, true);
                    ki6Var2.a((Runnable) objectVolatile);
                    ki6Var2.a(runnable2);
                    do {
                        unsafe = rx.a;
                        if (unsafe.compareAndSwapObject(f74Var, r, objectVolatile, ki6Var2)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(f74Var, j) == objectVolatile);
                    this = f74Var;
                    runnable = runnable2;
                }
            }
        }
        return false;
    }

    public abstract Thread m();

    public final boolean n() {
        xs xsVar = this.e;
        if (xsVar != null ? xsVar.isEmpty() : true) {
            Unsafe unsafe = rx.a;
            e74 e74Var = (e74) unsafe.getObjectVolatile(this, h);
            if (e74Var != null && e74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof ki6) {
                    long longVolatile = unsafe.getLongVolatile((ki6) objectVolatile, ki6.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == amd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, d74 d74Var) {
        zc3.w.p(j, d74Var);
    }

    public final void p(long j, d74 d74Var) {
        f74 f74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = rx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            f74Var = this;
            c = 1;
        } else {
            e74 e74Var = (e74) unsafe2.getObjectVolatile(this, j2);
            if (e74Var == null) {
                e74 e74Var2 = new e74();
                e74Var2.c = j;
                while (true) {
                    unsafe = rx.a;
                    f74Var = this;
                    if (unsafe.compareAndSwapObject(f74Var, h, (Object) null, e74Var2) || unsafe.getObjectVolatile(f74Var, j2) != null) {
                        break;
                    } else {
                        this = f74Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(f74Var, j2);
                objectVolatile.getClass();
                e74Var = (e74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                f74Var = this;
            }
            c = d74Var.c(j, e74Var, f74Var);
        }
        if (c != 0) {
            if (c == 1) {
                f74Var.o(j, d74Var);
                return;
            } else {
                if (c != 2) {
                    xob.c("unexpected result");
                    return;
                }
                return;
            }
        }
        e74 e74Var3 = (e74) unsafe2.getObjectVolatile(f74Var, j2);
        if (e74Var3 != null) {
            synchronized (e74Var3) {
                d74[] d74VarArr = e74Var3.a;
                r12 = d74VarArr != null ? d74VarArr[0] : null;
            }
        }
        if (r12 != d74Var || Thread.currentThread() == (m = f74Var.m())) {
            return;
        }
        LockSupport.unpark(m);
    }

    @Override // a74
    public void shutdown() {
        ct8 ct8Var;
        Unsafe unsafe;
        d74 d;
        qyb.a.set(null);
        rx.a.putIntVolatile(this, n, 1);
        ct8 ct8Var2 = amd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = rx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                ct8Var = ct8Var2;
                if (!(objectVolatile instanceof ki6)) {
                    if (objectVolatile == ct8Var) {
                        break;
                    }
                    ki6 ki6Var = new ki6(8, true);
                    ki6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = rx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, ki6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    ct8Var2 = ct8Var;
                } else {
                    ((ki6) objectVolatile).b();
                    break;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    ct8Var = ct8Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, ct8Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        ct8Var2 = ct8Var;
                    }
                }
                ct8Var2 = ct8Var;
            }
        }
        while (h() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            e74 e74Var = (e74) rx.a.getObjectVolatile(this, h);
            if (e74Var == null) {
                return;
            }
            synchronized (e74Var) {
                d = e74Var.b() > 0 ? e74Var.d(0) : null;
            }
            if (d == null) {
                return;
            } else {
                o(nanoTime, d);
            }
        }
    }
}
