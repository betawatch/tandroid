// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oz2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = qx.a.objectFieldOffset(oz2.class.getDeclaredField("workerCtl$volatile"));
    public final x9d a;
    public final yd9 b;
    public pz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ qz2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public oz2(qz2 qz2Var, int i) {
        this.n = qz2Var;
        setDaemon(true);
        setContextClassLoader(qz2.class.getClassLoader());
        this.a = new x9d();
        this.b = new yd9();
        this.c = pz2.d;
        this.nextParkedWorker = qz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final rpb a(boolean z) {
        rpb e;
        rpb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        pz2 pz2Var = this.c;
        qz2 qz2Var = this.n;
        rpb rpbVar = null;
        x9d x9dVar = this.a;
        pz2 pz2Var2 = pz2.a;
        if (pz2Var != pz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
            do {
                j = atomicLongFieldUpdater.get(qz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    x9dVar.getClass();
                    long j2 = x9d.f;
                    loop1: while (true) {
                        unsafe = qx.a;
                        rpb rpbVar2 = (rpb) unsafe.getObjectVolatile(x9dVar, j2);
                        if (rpbVar2 == null || !rpbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = qx.a;
                            if (unsafe2.compareAndSwapObject(x9dVar, x9d.f, rpbVar2, (Object) null)) {
                                rpbVar = rpbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(x9dVar, j2) == rpbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(x9dVar, x9d.e);
                    int intVolatile2 = unsafe.getIntVolatile(x9dVar, x9d.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || qx.a.getIntVolatile(x9dVar, x9d.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        rpb c = x9dVar.c(intVolatile2, true);
                        if (c != null) {
                            rpbVar = c;
                            break;
                        }
                    }
                    if (rpbVar != null) {
                        return rpbVar;
                    }
                    rpb rpbVar3 = (rpb) qz2Var.f.d();
                    return rpbVar3 == null ? i(1) : rpbVar3;
                }
            } while (!qz2.r.compareAndSet(qz2Var, j, j - 4398046511104L));
            this.c = pz2Var2;
        }
        if (z) {
            boolean z2 = d(qz2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            x9dVar.getClass();
            rpb rpbVar4 = (rpb) qx.a(x9d.f, x9dVar, null);
            if (rpbVar4 == null) {
                rpbVar4 = x9dVar.b();
            }
            if (rpbVar4 != null) {
                return rpbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            rpb e3 = e();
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

    public final rpb e() {
        int d = d(2);
        qz2 qz2Var = this.n;
        l35 l35Var = qz2Var.f;
        l35 l35Var2 = qz2Var.e;
        if (d == 0) {
            rpb rpbVar = (rpb) l35Var2.d();
            return rpbVar != null ? rpbVar : (rpb) l35Var.d();
        }
        rpb rpbVar2 = (rpb) l35Var.d();
        return rpbVar2 != null ? rpbVar2 : (rpb) l35Var2.d();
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

    public final boolean h(pz2 pz2Var) {
        pz2 pz2Var2 = this.c;
        boolean z = pz2Var2 == pz2.a;
        if (z) {
            qz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (pz2Var2 != pz2Var) {
            this.c = pz2Var;
        }
        return z;
    }

    public final rpb i(int i) {
        int i2;
        long j;
        rpb rpbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
        qz2 qz2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(qz2Var) & 2097151);
        rpb rpbVar2 = null;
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
            oz2 oz2Var = (oz2) qz2Var.h.b(d);
            if (oz2Var == null || oz2Var == this) {
                i2 = i4;
            } else {
                x9d x9dVar = oz2Var.a;
                if (i3 == 3) {
                    rpbVar = x9dVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    x9dVar.getClass();
                    Unsafe unsafe2 = qx.a;
                    int intVolatile = unsafe2.getIntVolatile(x9dVar, x9d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(x9dVar, x9d.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (qx.a.getIntVolatile(x9dVar, x9d.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        rpb c = x9dVar.c(intVolatile, z);
                        if (c != null) {
                            rpbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    rpbVar = rpbVar2;
                }
                yd9 yd9Var = this.b;
                if (rpbVar != null) {
                    yd9Var.a = rpbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = x9d.f;
                    while (true) {
                        rpb rpbVar3 = (rpb) qx.a.getObjectVolatile(x9dVar, j5);
                        if (rpbVar3 == null) {
                            break;
                        }
                        if (((rpbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        vpb.f.getClass();
                        x9d x9dVar2 = x9dVar;
                        long nanoTime = System.nanoTime() - rpbVar3.a;
                        long j6 = vpb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = qx.a;
                            if (unsafe.compareAndSwapObject(x9dVar2, x9d.f, rpbVar3, (Object) null)) {
                                yd9Var.a = rpbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(x9dVar2, j5) == rpbVar3);
                        x9dVar = x9dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    rpb rpbVar4 = (rpb) yd9Var.a;
                    yd9Var.a = null;
                    return rpbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            rpbVar2 = null;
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
        pz2 pz2Var;
        loop0: while (true) {
            boolean z = false;
            while (qz2.s.get(this.n) == 0) {
                pz2 pz2Var2 = this.c;
                pz2 pz2Var3 = pz2.e;
                if (pz2Var2 == pz2Var3) {
                    break loop0;
                }
                rpb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    qz2 qz2Var = this.n;
                    this.d = 0L;
                    if (this.c == pz2.c) {
                        this.c = pz2.b;
                    }
                    if (a.b) {
                        if (h(pz2.b) && !qz2Var.e() && !qz2Var.d(qz2.r.get(qz2Var))) {
                            qz2Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        qz2.r.addAndGet(qz2Var, -2097152L);
                        if (this.c != pz2Var3) {
                            this.c = pz2.d;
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
                        hu5 hu5Var = qz2.w;
                        if (obj != hu5Var) {
                            int i = -1;
                            qx.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != qz2.w) {
                                Unsafe unsafe = qx.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    qz2 qz2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = qz2.s;
                                    if (atomicIntegerFieldUpdater.get(qz2Var2) == 0) {
                                        pz2 pz2Var4 = this.c;
                                        pz2 pz2Var5 = pz2.e;
                                        if (pz2Var4 != pz2Var5) {
                                            h(pz2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                pz2Var = pz2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                pz2Var = pz2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                qz2 qz2Var3 = this.n;
                                                synchronized (qz2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(qz2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(qz2Var3) & 2097151)) > qz2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                qz2Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(qz2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = qz2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    oz2 oz2Var = (oz2) b;
                                                                    qz2Var3.h.c(i2, oz2Var);
                                                                    oz2Var.f(i2);
                                                                    qz2Var3.c(oz2Var, andDecrement, i2);
                                                                }
                                                                qz2Var3.h.c(andDecrement, null);
                                                                this.c = pz2Var;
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
                            qz2 qz2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = qz2.n;
                            if (this.nextParkedWorker == hu5Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(qz2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = qz2Var4.h.b((int) (j2 & 2097151));
                                    qz2 qz2Var5 = qz2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(qz2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        qz2Var4 = qz2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(pz2.c);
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
        h(pz2.e);
    }
}
