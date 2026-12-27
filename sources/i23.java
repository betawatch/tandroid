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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i23 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(i23.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(i23.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(i23.class, "_isTerminated$volatile");
    public static final cy2 w = new cy2("NOT_IN_STACK", (byte) 3);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final qb5 e;
    public final qb5 f;
    public final yt9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public i23(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            pfa.p(jl4.p(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            pfa.p(w50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            pfa.p(jl4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            pfa.p(g09.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new qb5();
        this.f = new qb5();
        this.h = new yt9((i + 1) << 1);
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
            g23 g23Var = new g23(this, i3);
            this.h.c(i3, g23Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            g23Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        amd dmdVar;
        h23 h23Var;
        emd.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof amd) {
            dmdVar = (amd) runnable;
            dmdVar.a = nanoTime;
            dmdVar.b = z;
        } else {
            dmdVar = new dmd(nanoTime, z, runnable);
        }
        boolean z2 = dmdVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        g23 g23Var = currentThread instanceof g23 ? (g23) currentThread : null;
        if (g23Var == null || g23Var.n != this) {
            g23Var = null;
        }
        if (g23Var != null && (h23Var = g23Var.c) != h23.e && (dmdVar.b || h23Var != h23.b)) {
            g23Var.h = true;
            z8f z8fVar = g23Var.a;
            z8fVar.getClass();
            dmdVar = (amd) cz.a(z8f.f, z8fVar, dmdVar);
            if (dmdVar != null) {
                AtomicReferenceArray atomicReferenceArray = z8fVar.a;
                if (z8fVar.a() != 127) {
                    if (dmdVar.b) {
                        z8f.c.incrementAndGet(z8fVar);
                    }
                    int intVolatile = cz.a.getIntVolatile(z8fVar, z8f.g) & q28.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, dmdVar);
                    z8f.b.incrementAndGet(z8fVar);
                }
            }
            dmdVar = null;
        }
        if (dmdVar != null) {
            if (!(dmdVar.b ? this.f.a(dmdVar) : this.e.a(dmdVar))) {
                throw new RejectedExecutionException(w50.k(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z2) {
            if (f() || e(addAndGet)) {
                return;
            }
            f();
            return;
        }
        if (f() || e(atomicLongFieldUpdater.get(this))) {
            return;
        }
        f();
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
        amd amdVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            g23 g23Var = currentThread instanceof g23 ? (g23) currentThread : null;
            if (g23Var == null || g23Var.n != this) {
                g23Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    g23 g23Var2 = (g23) b;
                    if (g23Var2 != g23Var) {
                        while (g23Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(g23Var2);
                            g23Var2.join(10000L);
                        }
                        z8f z8fVar = g23Var2.a;
                        qb5 qb5Var = this.f;
                        z8fVar.getClass();
                        amd amdVar2 = (amd) cz.a(z8f.f, z8fVar, null);
                        if (amdVar2 != null) {
                            qb5Var.a(amdVar2);
                        }
                        while (true) {
                            amd b2 = z8fVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                qb5Var.a(b2);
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
                if (g23Var != null) {
                    amdVar = g23Var.a(true);
                }
                amdVar = (amd) this.e.d();
                if (amdVar == null && (amdVar = (amd) this.f.d()) == null) {
                    break;
                }
                try {
                    amdVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (g23Var != null) {
                g23Var.h(h23.e);
            }
            n.set(this, 0L);
            r.set(this, 0L);
        }
    }

    public final void d(g23 g23Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = g23Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        g23 g23Var2 = (g23) c;
                        int b = g23Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = g23Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                i23 i23Var = this;
                if (atomicLongFieldUpdater.compareAndSet(i23Var, j, j3)) {
                    return;
                } else {
                    this = i23Var;
                }
            }
        }
    }

    public final boolean e(long j) {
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

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final boolean f() {
        i23 i23Var;
        cy2 cy2Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            g23 g23Var = (g23) this.h.b((int) (2097151 & j));
            if (g23Var == null) {
                g23Var = null;
                i23Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = g23Var.c();
                while (true) {
                    cy2Var = w;
                    if (c == cy2Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    g23 g23Var2 = (g23) c;
                    i = g23Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = g23Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    i23 i23Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(i23Var2, j, j2 | i);
                    i23Var = i23Var2;
                    if (compareAndSet) {
                        g23Var.g(cy2Var);
                    }
                    this = i23Var;
                } else {
                    continue;
                }
            }
            if (g23Var == null) {
                return false;
            }
            if (g23.r.compareAndSet(g23Var, -1, 0)) {
                LockSupport.unpark(g23Var);
                return true;
            }
            this = i23Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        yt9 yt9Var = this.h;
        int a = yt9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            g23 g23Var = (g23) yt9Var.b(i6);
            if (g23Var != null) {
                z8f z8fVar = g23Var.a;
                z8fVar.getClass();
                Object objectVolatile = cz.a.getObjectVolatile(z8fVar, z8f.f);
                int a2 = z8fVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = g23Var.c.ordinal();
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
                        throw new ju2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(he3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        rw2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        rw2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        rw2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
