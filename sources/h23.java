// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h23 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(h23.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = cz.a.objectFieldOffset(h23.class.getDeclaredField("workerCtl$volatile"));
    public final oaf a;
    public final zp9 b;
    public i23 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ j23 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public h23(j23 j23Var, int i) {
        this.n = j23Var;
        setDaemon(true);
        setContextClassLoader(j23.class.getClassLoader());
        this.a = new oaf();
        this.b = new zp9();
        this.c = i23.d;
        this.nextParkedWorker = j23.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final jnd a(boolean z) {
        jnd e;
        jnd e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        i23 i23Var = this.c;
        j23 j23Var = this.n;
        jnd jndVar = null;
        oaf oafVar = this.a;
        i23 i23Var2 = i23.a;
        if (i23Var != i23Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = j23.r;
            do {
                j = atomicLongFieldUpdater.get(j23Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    oafVar.getClass();
                    long j2 = oaf.f;
                    loop1: while (true) {
                        unsafe = cz.a;
                        jnd jndVar2 = (jnd) unsafe.getObjectVolatile(oafVar, j2);
                        if (jndVar2 == null || !jndVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cz.a;
                            if (unsafe2.compareAndSwapObject(oafVar, oaf.f, jndVar2, (Object) null)) {
                                jndVar = jndVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(oafVar, j2) == jndVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(oafVar, oaf.e);
                    int intVolatile2 = unsafe.getIntVolatile(oafVar, oaf.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || cz.a.getIntVolatile(oafVar, oaf.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        jnd c = oafVar.c(intVolatile2, true);
                        if (c != null) {
                            jndVar = c;
                            break;
                        }
                    }
                    if (jndVar != null) {
                        return jndVar;
                    }
                    jnd jndVar3 = (jnd) j23Var.f.d();
                    return jndVar3 == null ? i(1) : jndVar3;
                }
            } while (!j23.r.compareAndSet(j23Var, j, j - 4398046511104L));
            this.c = i23Var2;
        }
        if (z) {
            boolean z2 = d(j23Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            oafVar.getClass();
            jnd jndVar4 = (jnd) cz.a(oaf.f, oafVar, null);
            if (jndVar4 == null) {
                jndVar4 = oafVar.b();
            }
            if (jndVar4 != null) {
                return jndVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            jnd e3 = e();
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

    public final jnd e() {
        int d = d(2);
        j23 j23Var = this.n;
        rb5 rb5Var = j23Var.f;
        rb5 rb5Var2 = j23Var.e;
        if (d == 0) {
            jnd jndVar = (jnd) rb5Var2.d();
            return jndVar != null ? jndVar : (jnd) rb5Var.d();
        }
        jnd jndVar2 = (jnd) rb5Var.d();
        return jndVar2 != null ? jndVar2 : (jnd) rb5Var2.d();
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

    public final boolean h(i23 i23Var) {
        i23 i23Var2 = this.c;
        boolean z = i23Var2 == i23.a;
        if (z) {
            j23.r.addAndGet(this.n, 4398046511104L);
        }
        if (i23Var2 != i23Var) {
            this.c = i23Var;
        }
        return z;
    }

    public final jnd i(int i) {
        int i2;
        long j;
        jnd jndVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = j23.r;
        j23 j23Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(j23Var) & 2097151);
        jnd jndVar2 = null;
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
            h23 h23Var = (h23) j23Var.h.b(d);
            if (h23Var == null || h23Var == this) {
                i2 = i4;
            } else {
                oaf oafVar = h23Var.a;
                if (i3 == 3) {
                    jndVar = oafVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    oafVar.getClass();
                    Unsafe unsafe2 = cz.a;
                    int intVolatile = unsafe2.getIntVolatile(oafVar, oaf.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(oafVar, oaf.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (cz.a.getIntVolatile(oafVar, oaf.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        jnd c = oafVar.c(intVolatile, z);
                        if (c != null) {
                            jndVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    jndVar = jndVar2;
                }
                zp9 zp9Var = this.b;
                if (jndVar != null) {
                    zp9Var.a = jndVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = oaf.f;
                    while (true) {
                        jnd jndVar3 = (jnd) cz.a.getObjectVolatile(oafVar, j5);
                        if (jndVar3 == null) {
                            break;
                        }
                        if (((jndVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        nnd.f.getClass();
                        oaf oafVar2 = oafVar;
                        long nanoTime = System.nanoTime() - jndVar3.a;
                        long j6 = nnd.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cz.a;
                            if (unsafe.compareAndSwapObject(oafVar2, oaf.f, jndVar3, (Object) null)) {
                                zp9Var.a = jndVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(oafVar2, j5) == jndVar3);
                        oafVar = oafVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    jnd jndVar4 = (jnd) zp9Var.a;
                    zp9Var.a = null;
                    return jndVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            jndVar2 = null;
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
        i23 i23Var;
        loop0: while (true) {
            boolean z = false;
            while (j23.s.get(this.n) == 0) {
                i23 i23Var2 = this.c;
                i23 i23Var3 = i23.e;
                if (i23Var2 == i23Var3) {
                    break loop0;
                }
                jnd a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    j23 j23Var = this.n;
                    this.d = 0L;
                    if (this.c == i23.c) {
                        this.c = i23.b;
                    }
                    if (a.b) {
                        if (h(i23.b) && !j23Var.f() && !j23Var.e(j23.r.get(j23Var))) {
                            j23Var.f();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        j23.r.addAndGet(j23Var, -2097152L);
                        if (this.c != i23Var3) {
                            this.c = i23.d;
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
                        dy2 dy2Var = j23.w;
                        if (obj != dy2Var) {
                            int i = -1;
                            cz.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != j23.w) {
                                Unsafe unsafe = cz.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    j23 j23Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = j23.s;
                                    if (atomicIntegerFieldUpdater.get(j23Var2) == 0) {
                                        i23 i23Var4 = this.c;
                                        i23 i23Var5 = i23.e;
                                        if (i23Var4 != i23Var5) {
                                            h(i23.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                i23Var = i23Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                i23Var = i23Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                j23 j23Var3 = this.n;
                                                synchronized (j23Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(j23Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = j23.r;
                                                        if (((int) (atomicLongFieldUpdater.get(j23Var3) & 2097151)) > j23Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                j23Var3.d(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(j23Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = j23Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    h23 h23Var = (h23) b;
                                                                    j23Var3.h.c(i2, h23Var);
                                                                    h23Var.f(i2);
                                                                    j23Var3.d(h23Var, andDecrement, i2);
                                                                }
                                                                j23Var3.h.c(andDecrement, null);
                                                                this.c = i23Var;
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
                            j23 j23Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = j23.n;
                            if (this.nextParkedWorker == dy2Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(j23Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = j23Var4.h.b((int) (j2 & 2097151));
                                    j23 j23Var5 = j23Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(j23Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        j23Var4 = j23Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(i23.c);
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
        h(i23.e);
    }
}
