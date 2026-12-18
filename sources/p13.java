// default package

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class p13 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(p13.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(p13.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(p13.class, "_isTerminated$volatile");
    public static final cv3 w = new cv3("NOT_IN_STACK", (byte) 3);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final na5 e;
    public final na5 f;
    public final lt9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public p13(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            ffa.l(nk4.p(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            ffa.l(y40.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            ffa.l(nk4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            ffa.l(wz8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new na5();
        this.f = new na5();
        this.h = new lt9((i + 1) << 1);
        this.controlState$volatile = i << 42;
        this._isTerminated$volatile = 0;
    }

    public final int a() {
        synchronized (this.h) {
            if (s.get(this) != 0) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = r;
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.a) {
                return 0;
            }
            if (i >= this.b) {
                return 0;
            }
            int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i3 <= 0 || this.h.b(i3) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            n13 n13Var = new n13(this, i3);
            this.h.c(i3, n13Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            n13Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        d2c g2cVar;
        o13 o13Var;
        h2c.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof d2c) {
            g2cVar = (d2c) runnable;
            g2cVar.a = nanoTime;
            g2cVar.b = z;
        } else {
            g2cVar = new g2c(nanoTime, z, runnable);
        }
        boolean z2 = g2cVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        n13 n13Var = currentThread instanceof n13 ? (n13) currentThread : null;
        if (n13Var == null || n13Var.n != this) {
            n13Var = null;
        }
        if (n13Var != null && (o13Var = n13Var.c) != o13.e && (g2cVar.b || o13Var != o13.b)) {
            n13Var.h = true;
            uod uodVar = n13Var.a;
            uodVar.getClass();
            g2cVar = (d2c) ey.a(uod.f, uodVar, g2cVar);
            if (g2cVar != null) {
                AtomicReferenceArray atomicReferenceArray = uodVar.a;
                if (uodVar.a() != 127) {
                    if (g2cVar.b) {
                        uod.c.incrementAndGet(uodVar);
                    }
                    int intVolatile = ey.a.getIntVolatile(uodVar, uod.g) & v18.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, g2cVar);
                    uod.b.incrementAndGet(uodVar);
                }
            }
            g2cVar = null;
        }
        if (g2cVar != null) {
            if (!(g2cVar.b ? this.f.a(g2cVar) : this.e.a(g2cVar))) {
                throw new RejectedExecutionException(y40.k(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z2) {
            if (e() || d(addAndGet)) {
                return;
            }
            e();
            return;
        }
        if (e() || d(atomicLongFieldUpdater.get(this))) {
            return;
        }
        e();
    }

    public final void c(n13 n13Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = n13Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        n13 n13Var2 = (n13) c;
                        int b = n13Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = n13Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                p13 p13Var = this;
                if (atomicLongFieldUpdater.compareAndSet(p13Var, j, j3)) {
                    return;
                } else {
                    this = p13Var;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r1 == null) goto L37;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i;
        d2c d2cVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            n13 n13Var = currentThread instanceof n13 ? (n13) currentThread : null;
            if (n13Var == null || n13Var.n != this) {
                n13Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    n13 n13Var2 = (n13) b;
                    if (n13Var2 != n13Var) {
                        while (n13Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(n13Var2);
                            n13Var2.join(10000L);
                        }
                        uod uodVar = n13Var2.a;
                        na5 na5Var = this.f;
                        uodVar.getClass();
                        d2c d2cVar2 = (d2c) ey.a(uod.f, uodVar, null);
                        if (d2cVar2 != null) {
                            na5Var.a(d2cVar2);
                        }
                        while (true) {
                            d2c b2 = uodVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                na5Var.a(b2);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.f.b();
            this.e.b();
            while (true) {
                if (n13Var != null) {
                    d2cVar = n13Var.a(true);
                }
                d2cVar = (d2c) this.e.d();
                if (d2cVar == null && (d2cVar = (d2c) this.f.d()) == null) {
                    break;
                }
                try {
                    d2cVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (n13Var != null) {
                n13Var.h(o13.e);
            }
            n.set(this, 0L);
            r.set(this, 0L);
        }
    }

    public final boolean d(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.a;
        if (i < i2) {
            int a = a();
            if (a == 1 && i2 > 1) {
                a();
            }
            if (a > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        p13 p13Var;
        cv3 cv3Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            n13 n13Var = (n13) this.h.b((int) (2097151 & j));
            if (n13Var == null) {
                n13Var = null;
                p13Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = n13Var.c();
                while (true) {
                    cv3Var = w;
                    if (c == cv3Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    n13 n13Var2 = (n13) c;
                    i = n13Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = n13Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    p13 p13Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(p13Var2, j, j2 | i);
                    p13Var = p13Var2;
                    if (compareAndSet) {
                        n13Var.g(cv3Var);
                    }
                    this = p13Var;
                } else {
                    continue;
                }
            }
            if (n13Var == null) {
                return false;
            }
            if (n13.r.compareAndSet(n13Var, -1, 0)) {
                LockSupport.unpark(n13Var);
                return true;
            }
            this = p13Var;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        lt9 lt9Var = this.h;
        int a = lt9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            n13 n13Var = (n13) lt9Var.b(i6);
            if (n13Var != null) {
                uod uodVar = n13Var.a;
                uodVar.getClass();
                Object objectVolatile = ey.a.getObjectVolatile(uodVar, uod.f);
                int a2 = uodVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = n13Var.c.ordinal();
                if (ordinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(a2);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(a2);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i3++;
                } else if (ordinal == 3) {
                    i4++;
                    if (a2 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(a2);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        throw new pt2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(md3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        xv2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        xv2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        xv2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
