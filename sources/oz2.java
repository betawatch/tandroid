// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class oz2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = qx.a.objectFieldOffset(oz2.class.getDeclaredField("workerCtl$volatile"));
    public final y9d a;
    public final zd9 b;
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
        this.a = new y9d();
        this.b = new zd9();
        this.c = pz2.d;
        this.nextParkedWorker = qz2.w;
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
        pz2 pz2Var = this.c;
        qz2 qz2Var = this.n;
        spb spbVar = null;
        y9d y9dVar = this.a;
        pz2 pz2Var2 = pz2.a;
        if (pz2Var != pz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
            do {
                j = atomicLongFieldUpdater.get(qz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    y9dVar.getClass();
                    long j2 = y9d.f;
                    loop1: while (true) {
                        unsafe = qx.a;
                        spb spbVar2 = (spb) unsafe.getObjectVolatile(y9dVar, j2);
                        if (spbVar2 == null || !spbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = qx.a;
                            if (unsafe2.compareAndSwapObject(y9dVar, y9d.f, spbVar2, (Object) null)) {
                                spbVar = spbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(y9dVar, j2) == spbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(y9dVar, y9d.e);
                    int intVolatile2 = unsafe.getIntVolatile(y9dVar, y9d.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || qx.a.getIntVolatile(y9dVar, y9d.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        spb c = y9dVar.c(intVolatile2, true);
                        if (c != null) {
                            spbVar = c;
                            break;
                        }
                    }
                    if (spbVar != null) {
                        return spbVar;
                    }
                    spb spbVar3 = (spb) qz2Var.f.d();
                    return spbVar3 == null ? i(1) : spbVar3;
                }
            } while (!qz2.r.compareAndSet(qz2Var, j, j - 4398046511104L));
            this.c = pz2Var2;
        }
        if (z) {
            boolean z2 = d(qz2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            y9dVar.getClass();
            spb spbVar4 = (spb) qx.a(y9d.f, y9dVar, null);
            if (spbVar4 == null) {
                spbVar4 = y9dVar.b();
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
        qz2 qz2Var = this.n;
        m35 m35Var = qz2Var.f;
        m35 m35Var2 = qz2Var.e;
        if (d == 0) {
            spb spbVar = (spb) m35Var2.d();
            return spbVar != null ? spbVar : (spb) m35Var.d();
        }
        spb spbVar2 = (spb) m35Var.d();
        return spbVar2 != null ? spbVar2 : (spb) m35Var2.d();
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

    public final spb i(int i) {
        int i2;
        long j;
        spb spbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
        qz2 qz2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(qz2Var) & 2097151);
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
            oz2 oz2Var = (oz2) qz2Var.h.b(d);
            if (oz2Var == null || oz2Var == this) {
                i2 = i4;
            } else {
                y9d y9dVar = oz2Var.a;
                if (i3 == 3) {
                    spbVar = y9dVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    y9dVar.getClass();
                    Unsafe unsafe2 = qx.a;
                    int intVolatile = unsafe2.getIntVolatile(y9dVar, y9d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(y9dVar, y9d.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (qx.a.getIntVolatile(y9dVar, y9d.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        spb c = y9dVar.c(intVolatile, z);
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
                    long j5 = y9d.f;
                    while (true) {
                        spb spbVar3 = (spb) qx.a.getObjectVolatile(y9dVar, j5);
                        if (spbVar3 == null) {
                            break;
                        }
                        if (((spbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        wpb.f.getClass();
                        y9d y9dVar2 = y9dVar;
                        long nanoTime = System.nanoTime() - spbVar3.a;
                        long j6 = wpb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = qx.a;
                            if (unsafe.compareAndSwapObject(y9dVar2, y9d.f, spbVar3, (Object) null)) {
                                zd9Var.a = spbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(y9dVar2, j5) == spbVar3);
                        y9dVar = y9dVar2;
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
        pz2 pz2Var;
        loop0: while (true) {
            boolean z = false;
            while (qz2.s.get(this.n) == 0) {
                pz2 pz2Var2 = this.c;
                pz2 pz2Var3 = pz2.e;
                if (pz2Var2 == pz2Var3) {
                    break loop0;
                }
                spb a = a(this.h);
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
                        iu5 iu5Var = qz2.w;
                        if (obj != iu5Var) {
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
                            if (this.nextParkedWorker == iu5Var) {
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
