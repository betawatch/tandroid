// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oz2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = ny.a.objectFieldOffset(oz2.class.getDeclaredField("workerCtl$volatile"));
    public final t4g a;
    public final mi9 b;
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
        this.a = new t4g();
        this.b = new mi9();
        this.c = pz2.d;
        this.nextParkedWorker = qz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final she a(boolean z) {
        she e;
        she e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        pz2 pz2Var = this.c;
        qz2 qz2Var = this.n;
        she sheVar = null;
        t4g t4gVar = this.a;
        pz2 pz2Var2 = pz2.a;
        if (pz2Var != pz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
            do {
                j = atomicLongFieldUpdater.get(qz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    t4gVar.getClass();
                    long j2 = t4g.f;
                    loop1: while (true) {
                        unsafe = ny.a;
                        she sheVar2 = (she) unsafe.getObjectVolatile(t4gVar, j2);
                        if (sheVar2 == null || !sheVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ny.a;
                            if (unsafe2.compareAndSwapObject(t4gVar, t4g.f, sheVar2, (Object) null)) {
                                sheVar = sheVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(t4gVar, j2) == sheVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(t4gVar, t4g.e);
                    int intVolatile2 = unsafe.getIntVolatile(t4gVar, t4g.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || ny.a.getIntVolatile(t4gVar, t4g.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        she c = t4gVar.c(intVolatile2, true);
                        if (c != null) {
                            sheVar = c;
                            break;
                        }
                    }
                    if (sheVar != null) {
                        return sheVar;
                    }
                    she sheVar3 = (she) qz2Var.f.d();
                    return sheVar3 == null ? i(1) : sheVar3;
                }
            } while (!qz2.r.compareAndSet(qz2Var, j, j - 4398046511104L));
            this.c = pz2Var2;
        }
        if (z) {
            boolean z2 = d(qz2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            t4gVar.getClass();
            she sheVar4 = (she) ny.a(t4g.f, t4gVar, null);
            if (sheVar4 == null) {
                sheVar4 = t4gVar.b();
            }
            if (sheVar4 != null) {
                return sheVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            she e3 = e();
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

    public final she e() {
        int d = d(2);
        qz2 qz2Var = this.n;
        p75 p75Var = qz2Var.f;
        p75 p75Var2 = qz2Var.e;
        if (d == 0) {
            she sheVar = (she) p75Var2.d();
            return sheVar != null ? sheVar : (she) p75Var.d();
        }
        she sheVar2 = (she) p75Var.d();
        return sheVar2 != null ? sheVar2 : (she) p75Var2.d();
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

    public final she i(int i) {
        int i2;
        long j;
        she sheVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = qz2.r;
        qz2 qz2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(qz2Var) & 2097151);
        she sheVar2 = null;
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
                t4g t4gVar = oz2Var.a;
                if (i3 == 3) {
                    sheVar = t4gVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    t4gVar.getClass();
                    Unsafe unsafe2 = ny.a;
                    int intVolatile = unsafe2.getIntVolatile(t4gVar, t4g.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(t4gVar, t4g.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (ny.a.getIntVolatile(t4gVar, t4g.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        she c = t4gVar.c(intVolatile, z);
                        if (c != null) {
                            sheVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    sheVar = sheVar2;
                }
                mi9 mi9Var = this.b;
                if (sheVar != null) {
                    mi9Var.a = sheVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = t4g.f;
                    while (true) {
                        she sheVar3 = (she) ny.a.getObjectVolatile(t4gVar, j5);
                        if (sheVar3 == null) {
                            break;
                        }
                        if (((sheVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        xhe.f.getClass();
                        t4g t4gVar2 = t4gVar;
                        long nanoTime = System.nanoTime() - sheVar3.a;
                        long j6 = xhe.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ny.a;
                            if (unsafe.compareAndSwapObject(t4gVar2, t4g.f, sheVar3, (Object) null)) {
                                mi9Var.a = sheVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(t4gVar2, j5) == sheVar3);
                        t4gVar = t4gVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    she sheVar4 = (she) mi9Var.a;
                    mi9Var.a = null;
                    return sheVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            sheVar2 = null;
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
                she a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    qz2 qz2Var = this.n;
                    this.d = 0L;
                    if (this.c == pz2.c) {
                        this.c = pz2.b;
                    }
                    if (a.b) {
                        if (h(pz2.b) && !qz2Var.f() && !qz2Var.e(qz2.r.get(qz2Var))) {
                            qz2Var.f();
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
                        mv2 mv2Var = qz2.w;
                        if (obj != mv2Var) {
                            int i = -1;
                            ny.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != qz2.w) {
                                Unsafe unsafe = ny.a;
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
                                                                qz2Var3.d(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(qz2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = qz2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    oz2 oz2Var = (oz2) b;
                                                                    qz2Var3.h.c(i2, oz2Var);
                                                                    oz2Var.f(i2);
                                                                    qz2Var3.d(oz2Var, andDecrement, i2);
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
                            if (this.nextParkedWorker == mv2Var) {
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
