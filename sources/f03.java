// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class f03 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(f03.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = cy.a.objectFieldOffset(f03.class.getDeclaredField("workerCtl$volatile"));
    public final thd a;
    public final mj9 b;
    public g03 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ h03 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public f03(h03 h03Var, int i) {
        this.n = h03Var;
        setDaemon(true);
        setContextClassLoader(h03.class.getClassLoader());
        this.a = new thd();
        this.b = new mj9();
        this.c = g03.d;
        this.nextParkedWorker = h03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final jwb a(boolean z) {
        jwb e;
        jwb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        g03 g03Var = this.c;
        h03 h03Var = this.n;
        jwb jwbVar = null;
        thd thdVar = this.a;
        g03 g03Var2 = g03.a;
        if (g03Var != g03Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = h03.r;
            do {
                j = atomicLongFieldUpdater.get(h03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    thdVar.getClass();
                    long j2 = thd.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        jwb jwbVar2 = (jwb) unsafe.getObjectVolatile(thdVar, j2);
                        if (jwbVar2 == null || !jwbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(thdVar, thd.f, jwbVar2, (Object) null)) {
                                jwbVar = jwbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(thdVar, j2) == jwbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(thdVar, thd.e);
                    int intVolatile2 = unsafe.getIntVolatile(thdVar, thd.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || cy.a.getIntVolatile(thdVar, thd.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        jwb c = thdVar.c(intVolatile2, true);
                        if (c != null) {
                            jwbVar = c;
                            break;
                        }
                    }
                    if (jwbVar != null) {
                        return jwbVar;
                    }
                    jwb jwbVar3 = (jwb) h03Var.f.d();
                    return jwbVar3 == null ? i(1) : jwbVar3;
                }
            } while (!h03.r.compareAndSet(h03Var, j, j - 4398046511104L));
            this.c = g03Var2;
        }
        if (z) {
            boolean z2 = d(h03Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            thdVar.getClass();
            jwb jwbVar4 = (jwb) cy.a(thd.f, thdVar, null);
            if (jwbVar4 == null) {
                jwbVar4 = thdVar.b();
            }
            if (jwbVar4 != null) {
                return jwbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            jwb e3 = e();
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

    public final jwb e() {
        int d = d(2);
        h03 h03Var = this.n;
        j65 j65Var = h03Var.f;
        j65 j65Var2 = h03Var.e;
        if (d == 0) {
            jwb jwbVar = (jwb) j65Var2.d();
            return jwbVar != null ? jwbVar : (jwb) j65Var.d();
        }
        jwb jwbVar2 = (jwb) j65Var.d();
        return jwbVar2 != null ? jwbVar2 : (jwb) j65Var2.d();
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

    public final boolean h(g03 g03Var) {
        g03 g03Var2 = this.c;
        boolean z = g03Var2 == g03.a;
        if (z) {
            h03.r.addAndGet(this.n, 4398046511104L);
        }
        if (g03Var2 != g03Var) {
            this.c = g03Var;
        }
        return z;
    }

    public final jwb i(int i) {
        int i2;
        long j;
        jwb jwbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = h03.r;
        h03 h03Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(h03Var) & 2097151);
        jwb jwbVar2 = null;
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
            f03 f03Var = (f03) h03Var.h.b(d);
            if (f03Var == null || f03Var == this) {
                i2 = i4;
            } else {
                thd thdVar = f03Var.a;
                if (i3 == 3) {
                    jwbVar = thdVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    thdVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(thdVar, thd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(thdVar, thd.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (cy.a.getIntVolatile(thdVar, thd.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        jwb c = thdVar.c(intVolatile, z);
                        if (c != null) {
                            jwbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    jwbVar = jwbVar2;
                }
                mj9 mj9Var = this.b;
                if (jwbVar != null) {
                    mj9Var.a = jwbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = thd.f;
                    while (true) {
                        jwb jwbVar3 = (jwb) cy.a.getObjectVolatile(thdVar, j5);
                        if (jwbVar3 == null) {
                            break;
                        }
                        if (((jwbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        nwb.f.getClass();
                        thd thdVar2 = thdVar;
                        long nanoTime = System.nanoTime() - jwbVar3.a;
                        long j6 = nwb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(thdVar2, thd.f, jwbVar3, (Object) null)) {
                                mj9Var.a = jwbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(thdVar2, j5) == jwbVar3);
                        thdVar = thdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    jwb jwbVar4 = (jwb) mj9Var.a;
                    mj9Var.a = null;
                    return jwbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            jwbVar2 = null;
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
        g03 g03Var;
        loop0: while (true) {
            boolean z = false;
            while (h03.s.get(this.n) == 0) {
                g03 g03Var2 = this.c;
                g03 g03Var3 = g03.e;
                if (g03Var2 == g03Var3) {
                    break loop0;
                }
                jwb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    h03 h03Var = this.n;
                    this.d = 0L;
                    if (this.c == g03.c) {
                        this.c = g03.b;
                    }
                    if (a.b) {
                        if (h(g03.b) && !h03Var.f() && !h03Var.e(h03.r.get(h03Var))) {
                            h03Var.f();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        h03.r.addAndGet(h03Var, -2097152L);
                        if (this.c != g03Var3) {
                            this.c = g03.d;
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
                        kf3 kf3Var = h03.w;
                        if (obj != kf3Var) {
                            int i = -1;
                            cy.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != h03.w) {
                                Unsafe unsafe = cy.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    h03 h03Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h03.s;
                                    if (atomicIntegerFieldUpdater.get(h03Var2) == 0) {
                                        g03 g03Var4 = this.c;
                                        g03 g03Var5 = g03.e;
                                        if (g03Var4 != g03Var5) {
                                            h(g03.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                g03Var = g03Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                g03Var = g03Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                h03 h03Var3 = this.n;
                                                synchronized (h03Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(h03Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = h03.r;
                                                        if (((int) (atomicLongFieldUpdater.get(h03Var3) & 2097151)) > h03Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                h03Var3.d(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(h03Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = h03Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    f03 f03Var = (f03) b;
                                                                    h03Var3.h.c(i2, f03Var);
                                                                    f03Var.f(i2);
                                                                    h03Var3.d(f03Var, andDecrement, i2);
                                                                }
                                                                h03Var3.h.c(andDecrement, null);
                                                                this.c = g03Var;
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
                            h03 h03Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = h03.n;
                            if (this.nextParkedWorker == kf3Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(h03Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = h03Var4.h.b((int) (j2 & 2097151));
                                    h03 h03Var5 = h03Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(h03Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        h03Var4 = h03Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(g03.c);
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
        h(g03.e);
    }
}
