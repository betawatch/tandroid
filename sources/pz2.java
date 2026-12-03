// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pz2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(pz2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = rx.a.objectFieldOffset(pz2.class.getDeclaredField("workerCtl$volatile"));
    public final x9d a;
    public final zd9 b;
    public qz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ rz2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public pz2(rz2 rz2Var, int i) {
        this.n = rz2Var;
        setDaemon(true);
        setContextClassLoader(rz2.class.getClassLoader());
        this.a = new x9d();
        this.b = new zd9();
        this.c = qz2.d;
        this.nextParkedWorker = rz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final spb a(boolean z) {
        spb e;
        spb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        qz2 qz2Var = this.c;
        rz2 rz2Var = this.n;
        spb spbVar = null;
        x9d x9dVar = this.a;
        qz2 qz2Var2 = qz2.a;
        if (qz2Var != qz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = rz2.r;
            do {
                j = atomicLongFieldUpdater.get(rz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    x9dVar.getClass();
                    long j2 = x9d.f;
                    loop1: while (true) {
                        unsafe = rx.a;
                        spb spbVar2 = (spb) unsafe.getObjectVolatile(x9dVar, j2);
                        if (spbVar2 == null || !spbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = rx.a;
                            if (unsafe2.compareAndSwapObject(x9dVar, x9d.f, spbVar2, (Object) null)) {
                                spbVar = spbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(x9dVar, j2) == spbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(x9dVar, x9d.e);
                    int intVolatile2 = unsafe.getIntVolatile(x9dVar, x9d.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || rx.a.getIntVolatile(x9dVar, x9d.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        spb c = x9dVar.c(intVolatile2, true);
                        if (c != null) {
                            spbVar = c;
                            break;
                        }
                    }
                    if (spbVar != null) {
                        return spbVar;
                    }
                    spb spbVar3 = (spb) rz2Var.f.d();
                    return spbVar3 == null ? i(1) : spbVar3;
                }
            } while (!rz2.r.compareAndSet(rz2Var, j, j - 4398046511104L));
            this.c = qz2Var2;
        }
        if (z) {
            boolean z2 = d(rz2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            x9dVar.getClass();
            spb spbVar4 = (spb) rx.a(x9d.f, x9dVar, null);
            if (spbVar4 == null) {
                spbVar4 = x9dVar.b();
            }
            if (spbVar4 != null) {
                return spbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            spb e3 = e();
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

    public final spb e() {
        int d = d(2);
        rz2 rz2Var = this.n;
        n35 n35Var = rz2Var.f;
        n35 n35Var2 = rz2Var.e;
        if (d == 0) {
            spb spbVar = (spb) n35Var2.d();
            return spbVar != null ? spbVar : (spb) n35Var.d();
        }
        spb spbVar2 = (spb) n35Var.d();
        return spbVar2 != null ? spbVar2 : (spb) n35Var2.d();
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

    public final boolean h(qz2 qz2Var) {
        qz2 qz2Var2 = this.c;
        boolean z = qz2Var2 == qz2.a;
        if (z) {
            rz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (qz2Var2 != qz2Var) {
            this.c = qz2Var;
        }
        return z;
    }

    public final spb i(int i) {
        int i2;
        long j;
        spb spbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = rz2.r;
        rz2 rz2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(rz2Var) & 2097151);
        spb spbVar2 = null;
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
            pz2 pz2Var = (pz2) rz2Var.h.b(d);
            if (pz2Var == null || pz2Var == this) {
                i2 = i4;
            } else {
                x9d x9dVar = pz2Var.a;
                if (i3 == 3) {
                    spbVar = x9dVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    x9dVar.getClass();
                    Unsafe unsafe2 = rx.a;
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
                            if (rx.a.getIntVolatile(x9dVar, x9d.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        spb c = x9dVar.c(intVolatile, z);
                        if (c != null) {
                            spbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    spbVar = spbVar2;
                }
                zd9 zd9Var = this.b;
                if (spbVar != null) {
                    zd9Var.a = spbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = x9d.f;
                    while (true) {
                        spb spbVar3 = (spb) rx.a.getObjectVolatile(x9dVar, j5);
                        if (spbVar3 == null) {
                            break;
                        }
                        if (((spbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        wpb.f.getClass();
                        x9d x9dVar2 = x9dVar;
                        long nanoTime = System.nanoTime() - spbVar3.a;
                        long j6 = wpb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = rx.a;
                            if (unsafe.compareAndSwapObject(x9dVar2, x9d.f, spbVar3, (Object) null)) {
                                zd9Var.a = spbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(x9dVar2, j5) == spbVar3);
                        x9dVar = x9dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    spb spbVar4 = (spb) zd9Var.a;
                    zd9Var.a = null;
                    return spbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            spbVar2 = null;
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
        qz2 qz2Var;
        loop0: while (true) {
            boolean z = false;
            while (rz2.s.get(this.n) == 0) {
                qz2 qz2Var2 = this.c;
                qz2 qz2Var3 = qz2.e;
                if (qz2Var2 == qz2Var3) {
                    break loop0;
                }
                spb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    rz2 rz2Var = this.n;
                    this.d = 0L;
                    if (this.c == qz2.c) {
                        this.c = qz2.b;
                    }
                    if (a.b) {
                        if (h(qz2.b) && !rz2Var.e() && !rz2Var.d(rz2.r.get(rz2Var))) {
                            rz2Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        rz2.r.addAndGet(rz2Var, -2097152L);
                        if (this.c != qz2Var3) {
                            this.c = qz2.d;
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
                        ju5 ju5Var = rz2.w;
                        if (obj != ju5Var) {
                            int i = -1;
                            rx.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != rz2.w) {
                                Unsafe unsafe = rx.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    rz2 rz2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = rz2.s;
                                    if (atomicIntegerFieldUpdater.get(rz2Var2) == 0) {
                                        qz2 qz2Var4 = this.c;
                                        qz2 qz2Var5 = qz2.e;
                                        if (qz2Var4 != qz2Var5) {
                                            h(qz2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                qz2Var = qz2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                qz2Var = qz2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                rz2 rz2Var3 = this.n;
                                                synchronized (rz2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(rz2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = rz2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(rz2Var3) & 2097151)) > rz2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                rz2Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(rz2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = rz2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    pz2 pz2Var = (pz2) b;
                                                                    rz2Var3.h.c(i2, pz2Var);
                                                                    pz2Var.f(i2);
                                                                    rz2Var3.c(pz2Var, andDecrement, i2);
                                                                }
                                                                rz2Var3.h.c(andDecrement, null);
                                                                this.c = qz2Var;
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
                            rz2 rz2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = rz2.n;
                            if (this.nextParkedWorker == ju5Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(rz2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = rz2Var4.h.b((int) (j2 & 2097151));
                                    rz2 rz2Var5 = rz2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(rz2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        rz2Var4 = rz2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(qz2.c);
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
        h(qz2.e);
    }
}
