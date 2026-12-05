// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class oz2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = rx.a.objectFieldOffset(oz2.class.getDeclaredField("workerCtl$volatile"));
    public final mbd a;
    public final ef9 b;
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
        this.a = new mbd();
        this.b = new ef9();
        this.c = pz2.d;
        this.nextParkedWorker = qz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final frb a(boolean z) {
        frb e;
        frb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        pz2 pz2Var = this.c;
        qz2 qz2Var = this.n;
        frb frbVar = null;
        mbd mbdVar = this.a;
        pz2 pz2Var2 = pz2.a;
        if (pz2Var != pz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
            do {
                j = atomicLongFieldUpdater.get(qz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    mbdVar.getClass();
                    long j2 = mbd.f;
                    loop1: while (true) {
                        unsafe = rx.a;
                        frb frbVar2 = (frb) unsafe.getObjectVolatile(mbdVar, j2);
                        if (frbVar2 == null || !frbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = rx.a;
                            if (unsafe2.compareAndSwapObject(mbdVar, mbd.f, frbVar2, (Object) null)) {
                                frbVar = frbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(mbdVar, j2) == frbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(mbdVar, mbd.e);
                    int intVolatile2 = unsafe.getIntVolatile(mbdVar, mbd.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || rx.a.getIntVolatile(mbdVar, mbd.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        frb c = mbdVar.c(intVolatile2, true);
                        if (c != null) {
                            frbVar = c;
                            break;
                        }
                    }
                    if (frbVar != null) {
                        return frbVar;
                    }
                    frb frbVar3 = (frb) qz2Var.f.d();
                    return frbVar3 == null ? i(1) : frbVar3;
                }
            } while (!qz2.r.compareAndSet(qz2Var, j, j - 4398046511104L));
            this.c = pz2Var2;
        }
        if (z) {
            boolean z2 = d(qz2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            mbdVar.getClass();
            frb frbVar4 = (frb) rx.a(mbd.f, mbdVar, null);
            if (frbVar4 == null) {
                frbVar4 = mbdVar.b();
            }
            if (frbVar4 != null) {
                return frbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            frb e3 = e();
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

    public final frb e() {
        int d = d(2);
        qz2 qz2Var = this.n;
        v35 v35Var = qz2Var.f;
        v35 v35Var2 = qz2Var.e;
        if (d == 0) {
            frb frbVar = (frb) v35Var2.d();
            return frbVar != null ? frbVar : (frb) v35Var.d();
        }
        frb frbVar2 = (frb) v35Var.d();
        return frbVar2 != null ? frbVar2 : (frb) v35Var2.d();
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

    public final frb i(int i) {
        int i2;
        long j;
        frb frbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
        qz2 qz2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(qz2Var) & 2097151);
        frb frbVar2 = null;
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
                mbd mbdVar = oz2Var.a;
                if (i3 == 3) {
                    frbVar = mbdVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    mbdVar.getClass();
                    Unsafe unsafe2 = rx.a;
                    int intVolatile = unsafe2.getIntVolatile(mbdVar, mbd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(mbdVar, mbd.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (rx.a.getIntVolatile(mbdVar, mbd.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        frb c = mbdVar.c(intVolatile, z);
                        if (c != null) {
                            frbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    frbVar = frbVar2;
                }
                ef9 ef9Var = this.b;
                if (frbVar != null) {
                    ef9Var.a = frbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = mbd.f;
                    while (true) {
                        frb frbVar3 = (frb) rx.a.getObjectVolatile(mbdVar, j5);
                        if (frbVar3 == null) {
                            break;
                        }
                        if (((frbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        jrb.f.getClass();
                        mbd mbdVar2 = mbdVar;
                        long nanoTime = System.nanoTime() - frbVar3.a;
                        long j6 = jrb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = rx.a;
                            if (unsafe.compareAndSwapObject(mbdVar2, mbd.f, frbVar3, (Object) null)) {
                                ef9Var.a = frbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(mbdVar2, j5) == frbVar3);
                        mbdVar = mbdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    frb frbVar4 = (frb) ef9Var.a;
                    ef9Var.a = null;
                    return frbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            frbVar2 = null;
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
                frb a = a(this.h);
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
                        ct8 ct8Var = qz2.w;
                        if (obj != ct8Var) {
                            int i = -1;
                            rx.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != qz2.w) {
                                Unsafe unsafe = rx.a;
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
                            if (this.nextParkedWorker == ct8Var) {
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
