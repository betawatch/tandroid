// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class mz2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(mz2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = ny.a.objectFieldOffset(mz2.class.getDeclaredField("workerCtl$volatile"));
    public final y0g a;
    public final ug9 b;
    public nz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ oz2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public mz2(oz2 oz2Var, int i) {
        this.n = oz2Var;
        setDaemon(true);
        setContextClassLoader(oz2.class.getClassLoader());
        this.a = new y0g();
        this.b = new ug9();
        this.c = nz2.d;
        this.nextParkedWorker = oz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final wee a(boolean z) {
        wee e;
        wee e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        nz2 nz2Var = this.c;
        oz2 oz2Var = this.n;
        wee weeVar = null;
        y0g y0gVar = this.a;
        nz2 nz2Var2 = nz2.a;
        if (nz2Var != nz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = oz2.r;
            do {
                j = atomicLongFieldUpdater.get(oz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    y0gVar.getClass();
                    long j2 = y0g.f;
                    loop1: while (true) {
                        unsafe = ny.a;
                        wee weeVar2 = (wee) unsafe.getObjectVolatile(y0gVar, j2);
                        if (weeVar2 == null || !weeVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ny.a;
                            if (unsafe2.compareAndSwapObject(y0gVar, y0g.f, weeVar2, (Object) null)) {
                                weeVar = weeVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(y0gVar, j2) == weeVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(y0gVar, y0g.e);
                    int intVolatile2 = unsafe.getIntVolatile(y0gVar, y0g.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || ny.a.getIntVolatile(y0gVar, y0g.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        wee c = y0gVar.c(intVolatile2, true);
                        if (c != null) {
                            weeVar = c;
                            break;
                        }
                    }
                    if (weeVar != null) {
                        return weeVar;
                    }
                    wee weeVar3 = (wee) oz2Var.f.d();
                    return weeVar3 == null ? i(1) : weeVar3;
                }
            } while (!oz2.r.compareAndSet(oz2Var, j, j - 4398046511104L));
            this.c = nz2Var2;
        }
        if (z) {
            boolean z2 = d(oz2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            y0gVar.getClass();
            wee weeVar4 = (wee) ny.a(y0g.f, y0gVar, null);
            if (weeVar4 == null) {
                weeVar4 = y0gVar.b();
            }
            if (weeVar4 != null) {
                return weeVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            wee e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & ConnectionsManager.DEFAULT_DATACENTER_ID) % i;
    }

    public final wee e() {
        int d = d(2);
        oz2 oz2Var = this.n;
        o75 o75Var = oz2Var.f;
        o75 o75Var2 = oz2Var.e;
        if (d == 0) {
            wee weeVar = (wee) o75Var2.d();
            return weeVar != null ? weeVar : (wee) o75Var.d();
        }
        wee weeVar2 = (wee) o75Var.d();
        return weeVar2 != null ? weeVar2 : (wee) o75Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.n.d);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(nz2 nz2Var) {
        nz2 nz2Var2 = this.c;
        boolean z = nz2Var2 == nz2.a;
        if (z) {
            oz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (nz2Var2 != nz2Var) {
            this.c = nz2Var;
        }
        return z;
    }

    public final wee i(int i) {
        int i2;
        long j;
        wee weeVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = oz2.r;
        oz2 oz2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(oz2Var) & 2097151);
        wee weeVar2 = null;
        if (i4 < 2) {
            return null;
        }
        int d = d(i4);
        int i5 = 0;
        long j4 = Long.MAX_VALUE;
        while (i5 < i4) {
            d++;
            if (d > i4) {
                d = 1;
            }
            mz2 mz2Var = (mz2) oz2Var.h.b(d);
            if (mz2Var == null || mz2Var == this) {
                i2 = i4;
            } else {
                y0g y0gVar = mz2Var.a;
                if (i3 == 3) {
                    weeVar = y0gVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    y0gVar.getClass();
                    Unsafe unsafe2 = ny.a;
                    int intVolatile = unsafe2.getIntVolatile(y0gVar, y0g.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(y0gVar, y0g.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (ny.a.getIntVolatile(y0gVar, y0g.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        wee c = y0gVar.c(intVolatile, z);
                        if (c != null) {
                            weeVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    weeVar = weeVar2;
                }
                ug9 ug9Var = this.b;
                if (weeVar != null) {
                    ug9Var.a = weeVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = y0g.f;
                    while (true) {
                        wee weeVar3 = (wee) ny.a.getObjectVolatile(y0gVar, j5);
                        if (weeVar3 == null) {
                            break;
                        }
                        if (((weeVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        bfe.f.getClass();
                        y0g y0gVar2 = y0gVar;
                        long nanoTime = System.nanoTime() - weeVar3.a;
                        long j6 = bfe.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ny.a;
                            if (unsafe.compareAndSwapObject(y0gVar2, y0g.f, weeVar3, (Object) null)) {
                                ug9Var.a = weeVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(y0gVar2, j5) == weeVar3);
                        y0gVar = y0gVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    wee weeVar4 = (wee) ug9Var.a;
                    ug9Var.a = null;
                    return weeVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            weeVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        nz2 nz2Var;
        loop0: while (true) {
            boolean z = false;
            while (oz2.s.get(this.n) == 0) {
                nz2 nz2Var2 = this.c;
                nz2 nz2Var3 = nz2.e;
                if (nz2Var2 == nz2Var3) {
                    break loop0;
                }
                wee a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    oz2 oz2Var = this.n;
                    this.d = 0L;
                    if (this.c == nz2.c) {
                        this.c = nz2.b;
                    }
                    if (a.b) {
                        if (h(nz2.b) && !oz2Var.f() && !oz2Var.e(oz2.r.get(oz2Var))) {
                            oz2Var.f();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        oz2.r.addAndGet(oz2Var, -2097152L);
                        if (this.c != nz2Var3) {
                            this.c = nz2.d;
                        }
                    } else {
                        try {
                            a.run();
                        } catch (Throwable th2) {
                            Thread currentThread2 = Thread.currentThread();
                            currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th2);
                        }
                    }
                } else {
                    this.h = false;
                    if (this.e == 0) {
                        Object obj = this.nextParkedWorker;
                        lv2 lv2Var = oz2.w;
                        if (obj != lv2Var) {
                            int i = -1;
                            ny.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != oz2.w) {
                                Unsafe unsafe = ny.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    oz2 oz2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = oz2.s;
                                    if (atomicIntegerFieldUpdater.get(oz2Var2) == 0) {
                                        nz2 nz2Var4 = this.c;
                                        nz2 nz2Var5 = nz2.e;
                                        if (nz2Var4 != nz2Var5) {
                                            h(nz2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                nz2Var = nz2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                nz2Var = nz2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                oz2 oz2Var3 = this.n;
                                                synchronized (oz2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(oz2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = oz2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(oz2Var3) & 2097151)) > oz2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                oz2Var3.d(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(oz2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = oz2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    mz2 mz2Var = (mz2) b;
                                                                    oz2Var3.h.c(i2, mz2Var);
                                                                    mz2Var.f(i2);
                                                                    oz2Var3.d(mz2Var, andDecrement, i2);
                                                                }
                                                                oz2Var3.h.c(andDecrement, null);
                                                                this.c = nz2Var;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i = -1;
                                        }
                                    }
                                }
                            }
                        } else {
                            oz2 oz2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = oz2.n;
                            if (this.nextParkedWorker == lv2Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(oz2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = oz2Var4.h.b((int) (j2 & 2097151));
                                    oz2 oz2Var5 = oz2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(oz2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        oz2Var4 = oz2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(nz2.c);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.e);
                        this.e = 0L;
                    } else {
                        z = true;
                    }
                }
            }
            break loop0;
        }
        h(nz2.e);
    }
}
