// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class i03 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(i03.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = cy.a.objectFieldOffset(i03.class.getDeclaredField("workerCtl$volatile"));
    public final wdd a;
    public final lh9 b;
    public j03 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ k03 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public i03(k03 k03Var, int i) {
        this.n = k03Var;
        setDaemon(true);
        setContextClassLoader(k03.class.getClassLoader());
        this.a = new wdd();
        this.b = new lh9();
        this.c = j03.d;
        this.nextParkedWorker = k03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final ptb a(boolean z) {
        ptb e;
        ptb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        j03 j03Var = this.c;
        k03 k03Var = this.n;
        ptb ptbVar = null;
        wdd wddVar = this.a;
        j03 j03Var2 = j03.a;
        if (j03Var != j03Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
            do {
                j = atomicLongFieldUpdater.get(k03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    wddVar.getClass();
                    long j2 = wdd.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        ptb ptbVar2 = (ptb) unsafe.getObjectVolatile(wddVar, j2);
                        if (ptbVar2 == null || !ptbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(wddVar, wdd.f, ptbVar2, (Object) null)) {
                                ptbVar = ptbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(wddVar, j2) == ptbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(wddVar, wdd.e);
                    int intVolatile2 = unsafe.getIntVolatile(wddVar, wdd.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || cy.a.getIntVolatile(wddVar, wdd.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        ptb c = wddVar.c(intVolatile2, true);
                        if (c != null) {
                            ptbVar = c;
                            break;
                        }
                    }
                    if (ptbVar != null) {
                        return ptbVar;
                    }
                    ptb ptbVar3 = (ptb) k03Var.f.d();
                    return ptbVar3 == null ? i(1) : ptbVar3;
                }
            } while (!k03.r.compareAndSet(k03Var, j, j - 4398046511104L));
            this.c = j03Var2;
        }
        if (z) {
            boolean z2 = d(k03Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            wddVar.getClass();
            ptb ptbVar4 = (ptb) cy.a(wdd.f, wddVar, null);
            if (ptbVar4 == null) {
                ptbVar4 = wddVar.b();
            }
            if (ptbVar4 != null) {
                return ptbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            ptb e3 = e();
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

    public final ptb e() {
        int d = d(2);
        k03 k03Var = this.n;
        v55 v55Var = k03Var.f;
        v55 v55Var2 = k03Var.e;
        if (d == 0) {
            ptb ptbVar = (ptb) v55Var2.d();
            return ptbVar != null ? ptbVar : (ptb) v55Var.d();
        }
        ptb ptbVar2 = (ptb) v55Var.d();
        return ptbVar2 != null ? ptbVar2 : (ptb) v55Var2.d();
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

    public final boolean h(j03 j03Var) {
        j03 j03Var2 = this.c;
        boolean z = j03Var2 == j03.a;
        if (z) {
            k03.r.addAndGet(this.n, 4398046511104L);
        }
        if (j03Var2 != j03Var) {
            this.c = j03Var;
        }
        return z;
    }

    public final ptb i(int i) {
        int i2;
        long j;
        ptb ptbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
        k03 k03Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(k03Var) & 2097151);
        ptb ptbVar2 = null;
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
            i03 i03Var = (i03) k03Var.h.b(d);
            if (i03Var == null || i03Var == this) {
                i2 = i4;
            } else {
                wdd wddVar = i03Var.a;
                if (i3 == 3) {
                    ptbVar = wddVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    wddVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(wddVar, wdd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(wddVar, wdd.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (cy.a.getIntVolatile(wddVar, wdd.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        ptb c = wddVar.c(intVolatile, z);
                        if (c != null) {
                            ptbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    ptbVar = ptbVar2;
                }
                lh9 lh9Var = this.b;
                if (ptbVar != null) {
                    lh9Var.a = ptbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = wdd.f;
                    while (true) {
                        ptb ptbVar3 = (ptb) cy.a.getObjectVolatile(wddVar, j5);
                        if (ptbVar3 == null) {
                            break;
                        }
                        if (((ptbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        ttb.f.getClass();
                        wdd wddVar2 = wddVar;
                        long nanoTime = System.nanoTime() - ptbVar3.a;
                        long j6 = ttb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(wddVar2, wdd.f, ptbVar3, (Object) null)) {
                                lh9Var.a = ptbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(wddVar2, j5) == ptbVar3);
                        wddVar = wddVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    ptb ptbVar4 = (ptb) lh9Var.a;
                    lh9Var.a = null;
                    return ptbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            ptbVar2 = null;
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
        j03 j03Var;
        loop0: while (true) {
            boolean z = false;
            while (k03.s.get(this.n) == 0) {
                j03 j03Var2 = this.c;
                j03 j03Var3 = j03.e;
                if (j03Var2 == j03Var3) {
                    break loop0;
                }
                ptb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    k03 k03Var = this.n;
                    this.d = 0L;
                    if (this.c == j03.c) {
                        this.c = j03.b;
                    }
                    if (a.b) {
                        if (h(j03.b) && !k03Var.e() && !k03Var.d(k03.r.get(k03Var))) {
                            k03Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        k03.r.addAndGet(k03Var, -2097152L);
                        if (this.c != j03Var3) {
                            this.c = j03.d;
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
                        vk9 vk9Var = k03.w;
                        if (obj != vk9Var) {
                            int i = -1;
                            cy.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != k03.w) {
                                Unsafe unsafe = cy.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    k03 k03Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = k03.s;
                                    if (atomicIntegerFieldUpdater.get(k03Var2) == 0) {
                                        j03 j03Var4 = this.c;
                                        j03 j03Var5 = j03.e;
                                        if (j03Var4 != j03Var5) {
                                            h(j03.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                j03Var = j03Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                j03Var = j03Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                k03 k03Var3 = this.n;
                                                synchronized (k03Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(k03Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
                                                        if (((int) (atomicLongFieldUpdater.get(k03Var3) & 2097151)) > k03Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                k03Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(k03Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = k03Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    i03 i03Var = (i03) b;
                                                                    k03Var3.h.c(i2, i03Var);
                                                                    i03Var.f(i2);
                                                                    k03Var3.c(i03Var, andDecrement, i2);
                                                                }
                                                                k03Var3.h.c(andDecrement, null);
                                                                this.c = j03Var;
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
                            k03 k03Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = k03.n;
                            if (this.nextParkedWorker == vk9Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(k03Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = k03Var4.h.b((int) (j2 & 2097151));
                                    k03 k03Var5 = k03Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(k03Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        k03Var4 = k03Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(j03.c);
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
        h(j03.e);
    }
}
