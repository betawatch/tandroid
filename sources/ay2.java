// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ay2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(ay2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = ex.a.objectFieldOffset(ay2.class.getDeclaredField("workerCtl$volatile"));
    public final c6d a;
    public final xa9 b;
    public by2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ cy2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public ay2(cy2 cy2Var, int i) {
        this.n = cy2Var;
        setDaemon(true);
        setContextClassLoader(cy2.class.getClassLoader());
        this.a = new c6d();
        this.b = new xa9();
        this.c = by2.d;
        this.nextParkedWorker = cy2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final kmb a(boolean z) {
        kmb e;
        kmb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        by2 by2Var = this.c;
        cy2 cy2Var = this.n;
        kmb kmbVar = null;
        c6d c6dVar = this.a;
        by2 by2Var2 = by2.a;
        if (by2Var != by2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = cy2.r;
            do {
                j = atomicLongFieldUpdater.get(cy2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    c6dVar.getClass();
                    long j2 = c6d.f;
                    loop1: while (true) {
                        unsafe = ex.a;
                        kmb kmbVar2 = (kmb) unsafe.getObjectVolatile(c6dVar, j2);
                        if (kmbVar2 == null || !kmbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ex.a;
                            if (unsafe2.compareAndSwapObject(c6dVar, c6d.f, kmbVar2, (Object) null)) {
                                kmbVar = kmbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(c6dVar, j2) == kmbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(c6dVar, c6d.e);
                    int intVolatile2 = unsafe.getIntVolatile(c6dVar, c6d.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || ex.a.getIntVolatile(c6dVar, c6d.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        kmb c = c6dVar.c(intVolatile2, true);
                        if (c != null) {
                            kmbVar = c;
                            break;
                        }
                    }
                    if (kmbVar != null) {
                        return kmbVar;
                    }
                    kmb kmbVar3 = (kmb) cy2Var.f.d();
                    return kmbVar3 == null ? i(1) : kmbVar3;
                }
            } while (!cy2.r.compareAndSet(cy2Var, j, j - 4398046511104L));
            this.c = by2Var2;
        }
        if (z) {
            boolean z2 = d(cy2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            c6dVar.getClass();
            kmb kmbVar4 = (kmb) ex.a(c6d.f, c6dVar, null);
            if (kmbVar4 == null) {
                kmbVar4 = c6dVar.b();
            }
            if (kmbVar4 != null) {
                return kmbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            kmb e3 = e();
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

    public final kmb e() {
        int d = d(2);
        cy2 cy2Var = this.n;
        z05 z05Var = cy2Var.f;
        z05 z05Var2 = cy2Var.e;
        if (d == 0) {
            kmb kmbVar = (kmb) z05Var2.d();
            return kmbVar != null ? kmbVar : (kmb) z05Var.d();
        }
        kmb kmbVar2 = (kmb) z05Var.d();
        return kmbVar2 != null ? kmbVar2 : (kmb) z05Var2.d();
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

    public final boolean h(by2 by2Var) {
        by2 by2Var2 = this.c;
        boolean z = by2Var2 == by2.a;
        if (z) {
            cy2.r.addAndGet(this.n, 4398046511104L);
        }
        if (by2Var2 != by2Var) {
            this.c = by2Var;
        }
        return z;
    }

    public final kmb i(int i) {
        int i2;
        long j;
        kmb kmbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = cy2.r;
        cy2 cy2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(cy2Var) & 2097151);
        kmb kmbVar2 = null;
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
            ay2 ay2Var = (ay2) cy2Var.h.b(d);
            if (ay2Var == null || ay2Var == this) {
                i2 = i4;
            } else {
                c6d c6dVar = ay2Var.a;
                if (i3 == 3) {
                    kmbVar = c6dVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    c6dVar.getClass();
                    Unsafe unsafe2 = ex.a;
                    int intVolatile = unsafe2.getIntVolatile(c6dVar, c6d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(c6dVar, c6d.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (ex.a.getIntVolatile(c6dVar, c6d.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        kmb c = c6dVar.c(intVolatile, z);
                        if (c != null) {
                            kmbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    kmbVar = kmbVar2;
                }
                xa9 xa9Var = this.b;
                if (kmbVar != null) {
                    xa9Var.a = kmbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = c6d.f;
                    while (true) {
                        kmb kmbVar3 = (kmb) ex.a.getObjectVolatile(c6dVar, j5);
                        if (kmbVar3 == null) {
                            break;
                        }
                        if (((kmbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        omb.f.getClass();
                        c6d c6dVar2 = c6dVar;
                        long nanoTime = System.nanoTime() - kmbVar3.a;
                        long j6 = omb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ex.a;
                            if (unsafe.compareAndSwapObject(c6dVar2, c6d.f, kmbVar3, (Object) null)) {
                                xa9Var.a = kmbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(c6dVar2, j5) == kmbVar3);
                        c6dVar = c6dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    kmb kmbVar4 = (kmb) xa9Var.a;
                    xa9Var.a = null;
                    return kmbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            kmbVar2 = null;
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
        by2 by2Var;
        loop0: while (true) {
            boolean z = false;
            while (cy2.s.get(this.n) == 0) {
                by2 by2Var2 = this.c;
                by2 by2Var3 = by2.e;
                if (by2Var2 == by2Var3) {
                    break loop0;
                }
                kmb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    cy2 cy2Var = this.n;
                    this.d = 0L;
                    if (this.c == by2.c) {
                        this.c = by2.b;
                    }
                    if (a.b) {
                        if (h(by2.b) && !cy2Var.e() && !cy2Var.d(cy2.r.get(cy2Var))) {
                            cy2Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        cy2.r.addAndGet(cy2Var, -2097152L);
                        if (this.c != by2Var3) {
                            this.c = by2.d;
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
                        px5 px5Var = cy2.w;
                        if (obj != px5Var) {
                            int i = -1;
                            ex.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != cy2.w) {
                                Unsafe unsafe = ex.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    cy2 cy2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = cy2.s;
                                    if (atomicIntegerFieldUpdater.get(cy2Var2) == 0) {
                                        by2 by2Var4 = this.c;
                                        by2 by2Var5 = by2.e;
                                        if (by2Var4 != by2Var5) {
                                            h(by2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                by2Var = by2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                by2Var = by2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                cy2 cy2Var3 = this.n;
                                                synchronized (cy2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(cy2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = cy2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(cy2Var3) & 2097151)) > cy2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                cy2Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cy2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = cy2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    ay2 ay2Var = (ay2) b;
                                                                    cy2Var3.h.c(i2, ay2Var);
                                                                    ay2Var.f(i2);
                                                                    cy2Var3.c(ay2Var, andDecrement, i2);
                                                                }
                                                                cy2Var3.h.c(andDecrement, null);
                                                                this.c = by2Var;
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
                            cy2 cy2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = cy2.n;
                            if (this.nextParkedWorker == px5Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(cy2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = cy2Var4.h.b((int) (j2 & 2097151));
                                    cy2 cy2Var5 = cy2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(cy2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        cy2Var4 = cy2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(by2.c);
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
        h(by2.e);
    }
}
