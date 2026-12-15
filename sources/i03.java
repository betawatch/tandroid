// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class i03 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(i03.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = cy.a.objectFieldOffset(i03.class.getDeclaredField("workerCtl$volatile"));
    public final hed a;
    public final ph9 b;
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
        this.a = new hed();
        this.b = new ph9();
        this.c = j03.d;
        this.nextParkedWorker = k03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final ztb a(boolean z) {
        ztb e;
        ztb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        j03 j03Var = this.c;
        k03 k03Var = this.n;
        ztb ztbVar = null;
        hed hedVar = this.a;
        j03 j03Var2 = j03.a;
        if (j03Var != j03Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
            do {
                j = atomicLongFieldUpdater.get(k03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    hedVar.getClass();
                    long j2 = hed.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        ztb ztbVar2 = (ztb) unsafe.getObjectVolatile(hedVar, j2);
                        if (ztbVar2 == null || !ztbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(hedVar, hed.f, ztbVar2, (Object) null)) {
                                ztbVar = ztbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(hedVar, j2) == ztbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(hedVar, hed.e);
                    int intVolatile2 = unsafe.getIntVolatile(hedVar, hed.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || cy.a.getIntVolatile(hedVar, hed.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        ztb c = hedVar.c(intVolatile2, true);
                        if (c != null) {
                            ztbVar = c;
                            break;
                        }
                    }
                    if (ztbVar != null) {
                        return ztbVar;
                    }
                    ztb ztbVar3 = (ztb) k03Var.f.d();
                    return ztbVar3 == null ? i(1) : ztbVar3;
                }
            } while (!k03.r.compareAndSet(k03Var, j, j - 4398046511104L));
            this.c = j03Var2;
        }
        if (z) {
            boolean z2 = d(k03Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            hedVar.getClass();
            ztb ztbVar4 = (ztb) cy.a(hed.f, hedVar, null);
            if (ztbVar4 == null) {
                ztbVar4 = hedVar.b();
            }
            if (ztbVar4 != null) {
                return ztbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            ztb e3 = e();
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

    public final ztb e() {
        int d = d(2);
        k03 k03Var = this.n;
        y55 y55Var = k03Var.f;
        y55 y55Var2 = k03Var.e;
        if (d == 0) {
            ztb ztbVar = (ztb) y55Var2.d();
            return ztbVar != null ? ztbVar : (ztb) y55Var.d();
        }
        ztb ztbVar2 = (ztb) y55Var.d();
        return ztbVar2 != null ? ztbVar2 : (ztb) y55Var2.d();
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

    public final ztb i(int i) {
        int i2;
        long j;
        ztb ztbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k03.r;
        k03 k03Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(k03Var) & 2097151);
        ztb ztbVar2 = null;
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
                hed hedVar = i03Var.a;
                if (i3 == 3) {
                    ztbVar = hedVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    hedVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(hedVar, hed.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(hedVar, hed.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (cy.a.getIntVolatile(hedVar, hed.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        ztb c = hedVar.c(intVolatile, z);
                        if (c != null) {
                            ztbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    ztbVar = ztbVar2;
                }
                ph9 ph9Var = this.b;
                if (ztbVar != null) {
                    ph9Var.a = ztbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = hed.f;
                    while (true) {
                        ztb ztbVar3 = (ztb) cy.a.getObjectVolatile(hedVar, j5);
                        if (ztbVar3 == null) {
                            break;
                        }
                        if (((ztbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        dub.f.getClass();
                        hed hedVar2 = hedVar;
                        long nanoTime = System.nanoTime() - ztbVar3.a;
                        long j6 = dub.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(hedVar2, hed.f, ztbVar3, (Object) null)) {
                                ph9Var.a = ztbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(hedVar2, j5) == ztbVar3);
                        hedVar = hedVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    ztb ztbVar4 = (ztb) ph9Var.a;
                    ph9Var.a = null;
                    return ztbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            ztbVar2 = null;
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
                ztb a = a(this.h);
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
                        zk9 zk9Var = k03.w;
                        if (obj != zk9Var) {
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
                            if (this.nextParkedWorker == zk9Var) {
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
