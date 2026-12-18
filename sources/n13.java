// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n13 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(n13.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = ey.a.objectFieldOffset(n13.class.getDeclaredField("workerCtl$volatile"));
    public final uod a;
    public final mo9 b;
    public o13 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ p13 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public n13(p13 p13Var, int i) {
        this.n = p13Var;
        setDaemon(true);
        setContextClassLoader(p13.class.getClassLoader());
        this.a = new uod();
        this.b = new mo9();
        this.c = o13.d;
        this.nextParkedWorker = p13.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final d2c a(boolean z) {
        d2c e;
        d2c e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        o13 o13Var = this.c;
        p13 p13Var = this.n;
        d2c d2cVar = null;
        uod uodVar = this.a;
        o13 o13Var2 = o13.a;
        if (o13Var != o13Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = p13.r;
            do {
                j = atomicLongFieldUpdater.get(p13Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    uodVar.getClass();
                    long j2 = uod.f;
                    loop1: while (true) {
                        unsafe = ey.a;
                        d2c d2cVar2 = (d2c) unsafe.getObjectVolatile(uodVar, j2);
                        if (d2cVar2 == null || !d2cVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ey.a;
                            if (unsafe2.compareAndSwapObject(uodVar, uod.f, d2cVar2, (Object) null)) {
                                d2cVar = d2cVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(uodVar, j2) == d2cVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(uodVar, uod.e);
                    int intVolatile2 = unsafe.getIntVolatile(uodVar, uod.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || ey.a.getIntVolatile(uodVar, uod.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        d2c c = uodVar.c(intVolatile2, true);
                        if (c != null) {
                            d2cVar = c;
                            break;
                        }
                    }
                    if (d2cVar != null) {
                        return d2cVar;
                    }
                    d2c d2cVar3 = (d2c) p13Var.f.d();
                    return d2cVar3 == null ? i(1) : d2cVar3;
                }
            } while (!p13.r.compareAndSet(p13Var, j, j - 4398046511104L));
            this.c = o13Var2;
        }
        if (z) {
            boolean z2 = d(p13Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            uodVar.getClass();
            d2c d2cVar4 = (d2c) ey.a(uod.f, uodVar, null);
            if (d2cVar4 == null) {
                d2cVar4 = uodVar.b();
            }
            if (d2cVar4 != null) {
                return d2cVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            d2c e3 = e();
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

    public final d2c e() {
        int d = d(2);
        p13 p13Var = this.n;
        na5 na5Var = p13Var.f;
        na5 na5Var2 = p13Var.e;
        if (d == 0) {
            d2c d2cVar = (d2c) na5Var2.d();
            return d2cVar != null ? d2cVar : (d2c) na5Var.d();
        }
        d2c d2cVar2 = (d2c) na5Var.d();
        return d2cVar2 != null ? d2cVar2 : (d2c) na5Var2.d();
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

    public final boolean h(o13 o13Var) {
        o13 o13Var2 = this.c;
        boolean z = o13Var2 == o13.a;
        if (z) {
            p13.r.addAndGet(this.n, 4398046511104L);
        }
        if (o13Var2 != o13Var) {
            this.c = o13Var;
        }
        return z;
    }

    public final d2c i(int i) {
        int i2;
        long j;
        d2c d2cVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = p13.r;
        p13 p13Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(p13Var) & 2097151);
        d2c d2cVar2 = null;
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
            n13 n13Var = (n13) p13Var.h.b(d);
            if (n13Var == null || n13Var == this) {
                i2 = i4;
            } else {
                uod uodVar = n13Var.a;
                if (i3 == 3) {
                    d2cVar = uodVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    uodVar.getClass();
                    Unsafe unsafe2 = ey.a;
                    int intVolatile = unsafe2.getIntVolatile(uodVar, uod.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(uodVar, uod.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (ey.a.getIntVolatile(uodVar, uod.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        d2c c = uodVar.c(intVolatile, z);
                        if (c != null) {
                            d2cVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    d2cVar = d2cVar2;
                }
                mo9 mo9Var = this.b;
                if (d2cVar != null) {
                    mo9Var.a = d2cVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = uod.f;
                    while (true) {
                        d2c d2cVar3 = (d2c) ey.a.getObjectVolatile(uodVar, j5);
                        if (d2cVar3 == null) {
                            break;
                        }
                        if (((d2cVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        h2c.f.getClass();
                        uod uodVar2 = uodVar;
                        long nanoTime = System.nanoTime() - d2cVar3.a;
                        long j6 = h2c.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ey.a;
                            if (unsafe.compareAndSwapObject(uodVar2, uod.f, d2cVar3, (Object) null)) {
                                mo9Var.a = d2cVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(uodVar2, j5) == d2cVar3);
                        uodVar = uodVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    d2c d2cVar4 = (d2c) mo9Var.a;
                    mo9Var.a = null;
                    return d2cVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            d2cVar2 = null;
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
        o13 o13Var;
        loop0: while (true) {
            boolean z = false;
            while (p13.s.get(this.n) == 0) {
                o13 o13Var2 = this.c;
                o13 o13Var3 = o13.e;
                if (o13Var2 == o13Var3) {
                    break loop0;
                }
                d2c a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    p13 p13Var = this.n;
                    this.d = 0L;
                    if (this.c == o13.c) {
                        this.c = o13.b;
                    }
                    if (a.b) {
                        if (h(o13.b) && !p13Var.e() && !p13Var.d(p13.r.get(p13Var))) {
                            p13Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        p13.r.addAndGet(p13Var, -2097152L);
                        if (this.c != o13Var3) {
                            this.c = o13.d;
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
                        cv3 cv3Var = p13.w;
                        if (obj != cv3Var) {
                            int i = -1;
                            ey.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != p13.w) {
                                Unsafe unsafe = ey.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    p13 p13Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = p13.s;
                                    if (atomicIntegerFieldUpdater.get(p13Var2) == 0) {
                                        o13 o13Var4 = this.c;
                                        o13 o13Var5 = o13.e;
                                        if (o13Var4 != o13Var5) {
                                            h(o13.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                o13Var = o13Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                o13Var = o13Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                p13 p13Var3 = this.n;
                                                synchronized (p13Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(p13Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = p13.r;
                                                        if (((int) (atomicLongFieldUpdater.get(p13Var3) & 2097151)) > p13Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                p13Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(p13Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = p13Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    n13 n13Var = (n13) b;
                                                                    p13Var3.h.c(i2, n13Var);
                                                                    n13Var.f(i2);
                                                                    p13Var3.c(n13Var, andDecrement, i2);
                                                                }
                                                                p13Var3.h.c(andDecrement, null);
                                                                this.c = o13Var;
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
                            p13 p13Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = p13.n;
                            if (this.nextParkedWorker == cv3Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(p13Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = p13Var4.h.b((int) (j2 & 2097151));
                                    p13 p13Var5 = p13Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(p13Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        p13Var4 = p13Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(o13.c);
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
        h(o13.e);
    }
}
