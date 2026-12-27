// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g23 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(g23.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = cz.a.objectFieldOffset(g23.class.getDeclaredField("workerCtl$volatile"));
    public final z8f a;
    public final ap9 b;
    public h23 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ i23 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public g23(i23 i23Var, int i) {
        this.n = i23Var;
        setDaemon(true);
        setContextClassLoader(i23.class.getClassLoader());
        this.a = new z8f();
        this.b = new ap9();
        this.c = h23.d;
        this.nextParkedWorker = i23.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final amd a(boolean z) {
        amd e;
        amd e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        h23 h23Var = this.c;
        i23 i23Var = this.n;
        amd amdVar = null;
        z8f z8fVar = this.a;
        h23 h23Var2 = h23.a;
        if (h23Var != h23Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = i23.r;
            do {
                j = atomicLongFieldUpdater.get(i23Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    z8fVar.getClass();
                    long j2 = z8f.f;
                    loop1: while (true) {
                        unsafe = cz.a;
                        amd amdVar2 = (amd) unsafe.getObjectVolatile(z8fVar, j2);
                        if (amdVar2 == null || !amdVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cz.a;
                            if (unsafe2.compareAndSwapObject(z8fVar, z8f.f, amdVar2, (Object) null)) {
                                amdVar = amdVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(z8fVar, j2) == amdVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(z8fVar, z8f.e);
                    int intVolatile2 = unsafe.getIntVolatile(z8fVar, z8f.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || cz.a.getIntVolatile(z8fVar, z8f.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        amd c = z8fVar.c(intVolatile2, true);
                        if (c != null) {
                            amdVar = c;
                            break;
                        }
                    }
                    if (amdVar != null) {
                        return amdVar;
                    }
                    amd amdVar3 = (amd) i23Var.f.d();
                    return amdVar3 == null ? i(1) : amdVar3;
                }
            } while (!i23.r.compareAndSet(i23Var, j, j - 4398046511104L));
            this.c = h23Var2;
        }
        if (z) {
            boolean z2 = d(i23Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            z8fVar.getClass();
            amd amdVar4 = (amd) cz.a(z8f.f, z8fVar, null);
            if (amdVar4 == null) {
                amdVar4 = z8fVar.b();
            }
            if (amdVar4 != null) {
                return amdVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            amd e3 = e();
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

    public final amd e() {
        int d = d(2);
        i23 i23Var = this.n;
        qb5 qb5Var = i23Var.f;
        qb5 qb5Var2 = i23Var.e;
        if (d == 0) {
            amd amdVar = (amd) qb5Var2.d();
            return amdVar != null ? amdVar : (amd) qb5Var.d();
        }
        amd amdVar2 = (amd) qb5Var.d();
        return amdVar2 != null ? amdVar2 : (amd) qb5Var2.d();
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

    public final boolean h(h23 h23Var) {
        h23 h23Var2 = this.c;
        boolean z = h23Var2 == h23.a;
        if (z) {
            i23.r.addAndGet(this.n, 4398046511104L);
        }
        if (h23Var2 != h23Var) {
            this.c = h23Var;
        }
        return z;
    }

    public final amd i(int i) {
        int i2;
        long j;
        amd amdVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = i23.r;
        i23 i23Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(i23Var) & 2097151);
        amd amdVar2 = null;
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
            g23 g23Var = (g23) i23Var.h.b(d);
            if (g23Var == null || g23Var == this) {
                i2 = i4;
            } else {
                z8f z8fVar = g23Var.a;
                if (i3 == 3) {
                    amdVar = z8fVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    z8fVar.getClass();
                    Unsafe unsafe2 = cz.a;
                    int intVolatile = unsafe2.getIntVolatile(z8fVar, z8f.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(z8fVar, z8f.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (cz.a.getIntVolatile(z8fVar, z8f.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        amd c = z8fVar.c(intVolatile, z);
                        if (c != null) {
                            amdVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    amdVar = amdVar2;
                }
                ap9 ap9Var = this.b;
                if (amdVar != null) {
                    ap9Var.a = amdVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = z8f.f;
                    while (true) {
                        amd amdVar3 = (amd) cz.a.getObjectVolatile(z8fVar, j5);
                        if (amdVar3 == null) {
                            break;
                        }
                        if (((amdVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        emd.f.getClass();
                        z8f z8fVar2 = z8fVar;
                        long nanoTime = System.nanoTime() - amdVar3.a;
                        long j6 = emd.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cz.a;
                            if (unsafe.compareAndSwapObject(z8fVar2, z8f.f, amdVar3, (Object) null)) {
                                ap9Var.a = amdVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(z8fVar2, j5) == amdVar3);
                        z8fVar = z8fVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    amd amdVar4 = (amd) ap9Var.a;
                    ap9Var.a = null;
                    return amdVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            amdVar2 = null;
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
        h23 h23Var;
        loop0: while (true) {
            boolean z = false;
            while (i23.s.get(this.n) == 0) {
                h23 h23Var2 = this.c;
                h23 h23Var3 = h23.e;
                if (h23Var2 == h23Var3) {
                    break loop0;
                }
                amd a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    i23 i23Var = this.n;
                    this.d = 0L;
                    if (this.c == h23.c) {
                        this.c = h23.b;
                    }
                    if (a.b) {
                        if (h(h23.b) && !i23Var.f() && !i23Var.e(i23.r.get(i23Var))) {
                            i23Var.f();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        i23.r.addAndGet(i23Var, -2097152L);
                        if (this.c != h23Var3) {
                            this.c = h23.d;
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
                        cy2 cy2Var = i23.w;
                        if (obj != cy2Var) {
                            int i = -1;
                            cz.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != i23.w) {
                                Unsafe unsafe = cz.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    i23 i23Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = i23.s;
                                    if (atomicIntegerFieldUpdater.get(i23Var2) == 0) {
                                        h23 h23Var4 = this.c;
                                        h23 h23Var5 = h23.e;
                                        if (h23Var4 != h23Var5) {
                                            h(h23.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                h23Var = h23Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                h23Var = h23Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                i23 i23Var3 = this.n;
                                                synchronized (i23Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(i23Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = i23.r;
                                                        if (((int) (atomicLongFieldUpdater.get(i23Var3) & 2097151)) > i23Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                i23Var3.d(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(i23Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = i23Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    g23 g23Var = (g23) b;
                                                                    i23Var3.h.c(i2, g23Var);
                                                                    g23Var.f(i2);
                                                                    i23Var3.d(g23Var, andDecrement, i2);
                                                                }
                                                                i23Var3.h.c(andDecrement, null);
                                                                this.c = h23Var;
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
                            i23 i23Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = i23.n;
                            if (this.nextParkedWorker == cy2Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(i23Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = i23Var4.h.b((int) (j2 & 2097151));
                                    i23 i23Var5 = i23Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(i23Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        i23Var4 = i23Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(h23.c);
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
        h(h23.e);
    }
}
