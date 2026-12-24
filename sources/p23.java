// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p23 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(p23.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = ez.a.objectFieldOffset(p23.class.getDeclaredField("workerCtl$volatile"));
    public final jrd a;
    public final fq9 b;
    public q23 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ r23 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public p23(r23 r23Var, int i) {
        this.n = r23Var;
        setDaemon(true);
        setContextClassLoader(r23.class.getClassLoader());
        this.a = new jrd();
        this.b = new fq9();
        this.c = q23.d;
        this.nextParkedWorker = r23.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final e4c a(boolean z) {
        e4c e;
        e4c e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        q23 q23Var = this.c;
        r23 r23Var = this.n;
        e4c e4cVar = null;
        jrd jrdVar = this.a;
        q23 q23Var2 = q23.a;
        if (q23Var != q23Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = r23.r;
            do {
                j = atomicLongFieldUpdater.get(r23Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    jrdVar.getClass();
                    long j2 = jrd.f;
                    loop1: while (true) {
                        unsafe = ez.a;
                        e4c e4cVar2 = (e4c) unsafe.getObjectVolatile(jrdVar, j2);
                        if (e4cVar2 == null || !e4cVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ez.a;
                            if (unsafe2.compareAndSwapObject(jrdVar, jrd.f, e4cVar2, (Object) null)) {
                                e4cVar = e4cVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(jrdVar, j2) == e4cVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(jrdVar, jrd.e);
                    int intVolatile2 = unsafe.getIntVolatile(jrdVar, jrd.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || ez.a.getIntVolatile(jrdVar, jrd.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        e4c c = jrdVar.c(intVolatile2, true);
                        if (c != null) {
                            e4cVar = c;
                            break;
                        }
                    }
                    if (e4cVar != null) {
                        return e4cVar;
                    }
                    e4c e4cVar3 = (e4c) r23Var.f.d();
                    return e4cVar3 == null ? i(1) : e4cVar3;
                }
            } while (!r23.r.compareAndSet(r23Var, j, j - 4398046511104L));
            this.c = q23Var2;
        }
        if (z) {
            boolean z2 = d(r23Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            jrdVar.getClass();
            e4c e4cVar4 = (e4c) ez.a(jrd.f, jrdVar, null);
            if (e4cVar4 == null) {
                e4cVar4 = jrdVar.b();
            }
            if (e4cVar4 != null) {
                return e4cVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            e4c e3 = e();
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

    public final e4c e() {
        int d = d(2);
        r23 r23Var = this.n;
        xb5 xb5Var = r23Var.f;
        xb5 xb5Var2 = r23Var.e;
        if (d == 0) {
            e4c e4cVar = (e4c) xb5Var2.d();
            return e4cVar != null ? e4cVar : (e4c) xb5Var.d();
        }
        e4c e4cVar2 = (e4c) xb5Var.d();
        return e4cVar2 != null ? e4cVar2 : (e4c) xb5Var2.d();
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

    public final boolean h(q23 q23Var) {
        q23 q23Var2 = this.c;
        boolean z = q23Var2 == q23.a;
        if (z) {
            r23.r.addAndGet(this.n, 4398046511104L);
        }
        if (q23Var2 != q23Var) {
            this.c = q23Var;
        }
        return z;
    }

    public final e4c i(int i) {
        int i2;
        long j;
        e4c e4cVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r23.r;
        r23 r23Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(r23Var) & 2097151);
        e4c e4cVar2 = null;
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
            p23 p23Var = (p23) r23Var.h.b(d);
            if (p23Var == null || p23Var == this) {
                i2 = i4;
            } else {
                jrd jrdVar = p23Var.a;
                if (i3 == 3) {
                    e4cVar = jrdVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    jrdVar.getClass();
                    Unsafe unsafe2 = ez.a;
                    int intVolatile = unsafe2.getIntVolatile(jrdVar, jrd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(jrdVar, jrd.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (ez.a.getIntVolatile(jrdVar, jrd.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        e4c c = jrdVar.c(intVolatile, z);
                        if (c != null) {
                            e4cVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    e4cVar = e4cVar2;
                }
                fq9 fq9Var = this.b;
                if (e4cVar != null) {
                    fq9Var.a = e4cVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = jrd.f;
                    while (true) {
                        e4c e4cVar3 = (e4c) ez.a.getObjectVolatile(jrdVar, j5);
                        if (e4cVar3 == null) {
                            break;
                        }
                        if (((e4cVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        i4c.f.getClass();
                        jrd jrdVar2 = jrdVar;
                        long nanoTime = System.nanoTime() - e4cVar3.a;
                        long j6 = i4c.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ez.a;
                            if (unsafe.compareAndSwapObject(jrdVar2, jrd.f, e4cVar3, (Object) null)) {
                                fq9Var.a = e4cVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(jrdVar2, j5) == e4cVar3);
                        jrdVar = jrdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    e4c e4cVar4 = (e4c) fq9Var.a;
                    fq9Var.a = null;
                    return e4cVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            e4cVar2 = null;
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
        q23 q23Var;
        loop0: while (true) {
            boolean z = false;
            while (r23.s.get(this.n) == 0) {
                q23 q23Var2 = this.c;
                q23 q23Var3 = q23.e;
                if (q23Var2 == q23Var3) {
                    break loop0;
                }
                e4c a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    r23 r23Var = this.n;
                    this.d = 0L;
                    if (this.c == q23.c) {
                        this.c = q23.b;
                    }
                    if (a.b) {
                        if (h(q23.b) && !r23Var.f() && !r23Var.e(r23.r.get(r23Var))) {
                            r23Var.f();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        r23.r.addAndGet(r23Var, -2097152L);
                        if (this.c != q23Var3) {
                            this.c = q23.d;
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
                        e36 e36Var = r23.w;
                        if (obj != e36Var) {
                            int i = -1;
                            ez.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != r23.w) {
                                Unsafe unsafe = ez.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    r23 r23Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = r23.s;
                                    if (atomicIntegerFieldUpdater.get(r23Var2) == 0) {
                                        q23 q23Var4 = this.c;
                                        q23 q23Var5 = q23.e;
                                        if (q23Var4 != q23Var5) {
                                            h(q23.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                q23Var = q23Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                q23Var = q23Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                r23 r23Var3 = this.n;
                                                synchronized (r23Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(r23Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = r23.r;
                                                        if (((int) (atomicLongFieldUpdater.get(r23Var3) & 2097151)) > r23Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                r23Var3.d(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(r23Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = r23Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    p23 p23Var = (p23) b;
                                                                    r23Var3.h.c(i2, p23Var);
                                                                    p23Var.f(i2);
                                                                    r23Var3.d(p23Var, andDecrement, i2);
                                                                }
                                                                r23Var3.h.c(andDecrement, null);
                                                                this.c = q23Var;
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
                            r23 r23Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = r23.n;
                            if (this.nextParkedWorker == e36Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(r23Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = r23Var4.h.b((int) (j2 & 2097151));
                                    r23 r23Var5 = r23Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(r23Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        r23Var4 = r23Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(q23.c);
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
        h(q23.e);
    }
}
