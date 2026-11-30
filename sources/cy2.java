// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cy2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(cy2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = ex.a.objectFieldOffset(cy2.class.getDeclaredField("workerCtl$volatile"));
    public final v7d a;
    public final ec9 b;
    public dy2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ ey2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public cy2(ey2 ey2Var, int i) {
        this.n = ey2Var;
        setDaemon(true);
        setContextClassLoader(ey2.class.getClassLoader());
        this.a = new v7d();
        this.b = new ec9();
        this.c = dy2.d;
        this.nextParkedWorker = ey2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final snb a(boolean z) {
        snb e;
        snb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        dy2 dy2Var = this.c;
        ey2 ey2Var = this.n;
        snb snbVar = null;
        v7d v7dVar = this.a;
        dy2 dy2Var2 = dy2.a;
        if (dy2Var != dy2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ey2.r;
            do {
                j = atomicLongFieldUpdater.get(ey2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    v7dVar.getClass();
                    long j2 = v7d.f;
                    loop1: while (true) {
                        unsafe = ex.a;
                        snb snbVar2 = (snb) unsafe.getObjectVolatile(v7dVar, j2);
                        if (snbVar2 == null || !snbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ex.a;
                            if (unsafe2.compareAndSwapObject(v7dVar, v7d.f, snbVar2, (Object) null)) {
                                snbVar = snbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(v7dVar, j2) == snbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(v7dVar, v7d.e);
                    int intVolatile2 = unsafe.getIntVolatile(v7dVar, v7d.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || ex.a.getIntVolatile(v7dVar, v7d.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        snb c = v7dVar.c(intVolatile2, true);
                        if (c != null) {
                            snbVar = c;
                            break;
                        }
                    }
                    if (snbVar != null) {
                        return snbVar;
                    }
                    snb snbVar3 = (snb) ey2Var.f.d();
                    return snbVar3 == null ? i(1) : snbVar3;
                }
            } while (!ey2.r.compareAndSet(ey2Var, j, j - 4398046511104L));
            this.c = dy2Var2;
        }
        if (z) {
            boolean z2 = d(ey2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            v7dVar.getClass();
            snb snbVar4 = (snb) ex.a(v7d.f, v7dVar, null);
            if (snbVar4 == null) {
                snbVar4 = v7dVar.b();
            }
            if (snbVar4 != null) {
                return snbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            snb e3 = e();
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

    public final snb e() {
        int d = d(2);
        ey2 ey2Var = this.n;
        u15 u15Var = ey2Var.f;
        u15 u15Var2 = ey2Var.e;
        if (d == 0) {
            snb snbVar = (snb) u15Var2.d();
            return snbVar != null ? snbVar : (snb) u15Var.d();
        }
        snb snbVar2 = (snb) u15Var.d();
        return snbVar2 != null ? snbVar2 : (snb) u15Var2.d();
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

    public final boolean h(dy2 dy2Var) {
        dy2 dy2Var2 = this.c;
        boolean z = dy2Var2 == dy2.a;
        if (z) {
            ey2.r.addAndGet(this.n, 4398046511104L);
        }
        if (dy2Var2 != dy2Var) {
            this.c = dy2Var;
        }
        return z;
    }

    public final snb i(int i) {
        int i2;
        long j;
        snb snbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ey2.r;
        ey2 ey2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(ey2Var) & 2097151);
        snb snbVar2 = null;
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
            cy2 cy2Var = (cy2) ey2Var.h.b(d);
            if (cy2Var == null || cy2Var == this) {
                i2 = i4;
            } else {
                v7d v7dVar = cy2Var.a;
                if (i3 == 3) {
                    snbVar = v7dVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    v7dVar.getClass();
                    Unsafe unsafe2 = ex.a;
                    int intVolatile = unsafe2.getIntVolatile(v7dVar, v7d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(v7dVar, v7d.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (ex.a.getIntVolatile(v7dVar, v7d.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        snb c = v7dVar.c(intVolatile, z);
                        if (c != null) {
                            snbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    snbVar = snbVar2;
                }
                ec9 ec9Var = this.b;
                if (snbVar != null) {
                    ec9Var.a = snbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = v7d.f;
                    while (true) {
                        snb snbVar3 = (snb) ex.a.getObjectVolatile(v7dVar, j5);
                        if (snbVar3 == null) {
                            break;
                        }
                        if (((snbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        wnb.f.getClass();
                        v7d v7dVar2 = v7dVar;
                        long nanoTime = System.nanoTime() - snbVar3.a;
                        long j6 = wnb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ex.a;
                            if (unsafe.compareAndSwapObject(v7dVar2, v7d.f, snbVar3, (Object) null)) {
                                ec9Var.a = snbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(v7dVar2, j5) == snbVar3);
                        v7dVar = v7dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    snb snbVar4 = (snb) ec9Var.a;
                    ec9Var.a = null;
                    return snbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            snbVar2 = null;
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
        dy2 dy2Var;
        loop0: while (true) {
            boolean z = false;
            while (ey2.s.get(this.n) == 0) {
                dy2 dy2Var2 = this.c;
                dy2 dy2Var3 = dy2.e;
                if (dy2Var2 == dy2Var3) {
                    break loop0;
                }
                snb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    ey2 ey2Var = this.n;
                    this.d = 0L;
                    if (this.c == dy2.c) {
                        this.c = dy2.b;
                    }
                    if (a.b) {
                        if (h(dy2.b) && !ey2Var.e() && !ey2Var.d(ey2.r.get(ey2Var))) {
                            ey2Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        ey2.r.addAndGet(ey2Var, -2097152L);
                        if (this.c != dy2Var3) {
                            this.c = dy2.d;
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
                        sy5 sy5Var = ey2.w;
                        if (obj != sy5Var) {
                            int i = -1;
                            ex.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != ey2.w) {
                                Unsafe unsafe = ex.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    ey2 ey2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ey2.s;
                                    if (atomicIntegerFieldUpdater.get(ey2Var2) == 0) {
                                        dy2 dy2Var4 = this.c;
                                        dy2 dy2Var5 = dy2.e;
                                        if (dy2Var4 != dy2Var5) {
                                            h(dy2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                dy2Var = dy2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                dy2Var = dy2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                ey2 ey2Var3 = this.n;
                                                synchronized (ey2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(ey2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = ey2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(ey2Var3) & 2097151)) > ey2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                ey2Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(ey2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = ey2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    cy2 cy2Var = (cy2) b;
                                                                    ey2Var3.h.c(i2, cy2Var);
                                                                    cy2Var.f(i2);
                                                                    ey2Var3.c(cy2Var, andDecrement, i2);
                                                                }
                                                                ey2Var3.h.c(andDecrement, null);
                                                                this.c = dy2Var;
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
                            ey2 ey2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = ey2.n;
                            if (this.nextParkedWorker == sy5Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(ey2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = ey2Var4.h.b((int) (j2 & 2097151));
                                    ey2 ey2Var5 = ey2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(ey2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        ey2Var4 = ey2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(dy2.c);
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
        h(dy2.e);
    }
}
