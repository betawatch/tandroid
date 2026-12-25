// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n23 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(n23.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = ez.a.objectFieldOffset(n23.class.getDeclaredField("workerCtl$volatile"));
    public final aqd a;
    public final fp9 b;
    public o23 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ p23 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public n23(p23 p23Var, int i) {
        this.n = p23Var;
        setDaemon(true);
        setContextClassLoader(p23.class.getClassLoader());
        this.a = new aqd();
        this.b = new fp9();
        this.c = o23.d;
        this.nextParkedWorker = p23.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final y2c a(boolean z) {
        y2c e;
        y2c e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        o23 o23Var = this.c;
        p23 p23Var = this.n;
        y2c y2cVar = null;
        aqd aqdVar = this.a;
        o23 o23Var2 = o23.a;
        if (o23Var != o23Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = p23.r;
            do {
                j = atomicLongFieldUpdater.get(p23Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    aqdVar.getClass();
                    long j2 = aqd.f;
                    loop1: while (true) {
                        unsafe = ez.a;
                        y2c y2cVar2 = (y2c) unsafe.getObjectVolatile(aqdVar, j2);
                        if (y2cVar2 == null || !y2cVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ez.a;
                            if (unsafe2.compareAndSwapObject(aqdVar, aqd.f, y2cVar2, (Object) null)) {
                                y2cVar = y2cVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(aqdVar, j2) == y2cVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(aqdVar, aqd.e);
                    int intVolatile2 = unsafe.getIntVolatile(aqdVar, aqd.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || ez.a.getIntVolatile(aqdVar, aqd.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        y2c c = aqdVar.c(intVolatile2, true);
                        if (c != null) {
                            y2cVar = c;
                            break;
                        }
                    }
                    if (y2cVar != null) {
                        return y2cVar;
                    }
                    y2c y2cVar3 = (y2c) p23Var.f.d();
                    return y2cVar3 == null ? i(1) : y2cVar3;
                }
            } while (!p23.r.compareAndSet(p23Var, j, j - 4398046511104L));
            this.c = o23Var2;
        }
        if (z) {
            boolean z2 = d(p23Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            aqdVar.getClass();
            y2c y2cVar4 = (y2c) ez.a(aqd.f, aqdVar, null);
            if (y2cVar4 == null) {
                y2cVar4 = aqdVar.b();
            }
            if (y2cVar4 != null) {
                return y2cVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            y2c e3 = e();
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

    public final y2c e() {
        int d = d(2);
        p23 p23Var = this.n;
        ub5 ub5Var = p23Var.f;
        ub5 ub5Var2 = p23Var.e;
        if (d == 0) {
            y2c y2cVar = (y2c) ub5Var2.d();
            return y2cVar != null ? y2cVar : (y2c) ub5Var.d();
        }
        y2c y2cVar2 = (y2c) ub5Var.d();
        return y2cVar2 != null ? y2cVar2 : (y2c) ub5Var2.d();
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

    public final boolean h(o23 o23Var) {
        o23 o23Var2 = this.c;
        boolean z = o23Var2 == o23.a;
        if (z) {
            p23.r.addAndGet(this.n, 4398046511104L);
        }
        if (o23Var2 != o23Var) {
            this.c = o23Var;
        }
        return z;
    }

    public final y2c i(int i) {
        int i2;
        long j;
        y2c y2cVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p23.r;
        p23 p23Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(p23Var) & 2097151);
        y2c y2cVar2 = null;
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
            n23 n23Var = (n23) p23Var.h.b(d);
            if (n23Var == null || n23Var == this) {
                i2 = i4;
            } else {
                aqd aqdVar = n23Var.a;
                if (i3 == 3) {
                    y2cVar = aqdVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    aqdVar.getClass();
                    Unsafe unsafe2 = ez.a;
                    int intVolatile = unsafe2.getIntVolatile(aqdVar, aqd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(aqdVar, aqd.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (ez.a.getIntVolatile(aqdVar, aqd.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        y2c c = aqdVar.c(intVolatile, z);
                        if (c != null) {
                            y2cVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    y2cVar = y2cVar2;
                }
                fp9 fp9Var = this.b;
                if (y2cVar != null) {
                    fp9Var.a = y2cVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = aqd.f;
                    while (true) {
                        y2c y2cVar3 = (y2c) ez.a.getObjectVolatile(aqdVar, j5);
                        if (y2cVar3 == null) {
                            break;
                        }
                        if (((y2cVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        c3c.f.getClass();
                        aqd aqdVar2 = aqdVar;
                        long nanoTime = System.nanoTime() - y2cVar3.a;
                        long j6 = c3c.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ez.a;
                            if (unsafe.compareAndSwapObject(aqdVar2, aqd.f, y2cVar3, (Object) null)) {
                                fp9Var.a = y2cVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(aqdVar2, j5) == y2cVar3);
                        aqdVar = aqdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    y2c y2cVar4 = (y2c) fp9Var.a;
                    fp9Var.a = null;
                    return y2cVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            y2cVar2 = null;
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
        o23 o23Var;
        loop0: while (true) {
            boolean z = false;
            while (p23.s.get(this.n) == 0) {
                o23 o23Var2 = this.c;
                o23 o23Var3 = o23.e;
                if (o23Var2 == o23Var3) {
                    break loop0;
                }
                y2c a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    p23 p23Var = this.n;
                    this.d = 0L;
                    if (this.c == o23.c) {
                        this.c = o23.b;
                    }
                    if (a.b) {
                        if (h(o23.b) && !p23Var.f() && !p23Var.e(p23.r.get(p23Var))) {
                            p23Var.f();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        p23.r.addAndGet(p23Var, -2097152L);
                        if (this.c != o23Var3) {
                            this.c = o23.d;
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
                        a36 a36Var = p23.w;
                        if (obj != a36Var) {
                            int i = -1;
                            ez.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != p23.w) {
                                Unsafe unsafe = ez.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    p23 p23Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = p23.s;
                                    if (atomicIntegerFieldUpdater.get(p23Var2) == 0) {
                                        o23 o23Var4 = this.c;
                                        o23 o23Var5 = o23.e;
                                        if (o23Var4 != o23Var5) {
                                            h(o23.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                o23Var = o23Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                o23Var = o23Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                p23 p23Var3 = this.n;
                                                synchronized (p23Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(p23Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = p23.r;
                                                        if (((int) (atomicLongFieldUpdater.get(p23Var3) & 2097151)) > p23Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                p23Var3.d(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(p23Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = p23Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    n23 n23Var = (n23) b;
                                                                    p23Var3.h.c(i2, n23Var);
                                                                    n23Var.f(i2);
                                                                    p23Var3.d(n23Var, andDecrement, i2);
                                                                }
                                                                p23Var3.h.c(andDecrement, null);
                                                                this.c = o23Var;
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
                            p23 p23Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = p23.n;
                            if (this.nextParkedWorker == a36Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(p23Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = p23Var4.h.b((int) (j2 & 2097151));
                                    p23 p23Var5 = p23Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(p23Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        p23Var4 = p23Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(o23.c);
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
        h(o23.e);
    }
}
