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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ey2 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(ey2.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(ey2.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(ey2.class, "_isTerminated$volatile");
    public static final sy5 w = new sy5("NOT_IN_STACK", (byte) 1);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final u15 e;
    public final u15 f;
    public final hh9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public ey2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            qja.h(se4.o(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            qja.h(b00.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            qja.h(se4.o(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            qja.h(tn8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new u15();
        this.f = new u15();
        this.h = new hh9((i + 1) << 1);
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
            cy2 cy2Var = new cy2(this, i3);
            this.h.c(i3, cy2Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            cy2Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        snb vnbVar;
        dy2 dy2Var;
        wnb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof snb) {
            vnbVar = (snb) runnable;
            vnbVar.a = nanoTime;
            vnbVar.b = z;
        } else {
            vnbVar = new vnb(nanoTime, z, runnable);
        }
        boolean z2 = vnbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        cy2 cy2Var = currentThread instanceof cy2 ? (cy2) currentThread : null;
        if (cy2Var == null || cy2Var.n != this) {
            cy2Var = null;
        }
        if (cy2Var != null && (dy2Var = cy2Var.c) != dy2.e && (vnbVar.b || dy2Var != dy2.b)) {
            cy2Var.h = true;
            v7d v7dVar = cy2Var.a;
            v7dVar.getClass();
            vnbVar = (snb) ex.a(v7d.f, v7dVar, vnbVar);
            if (vnbVar != null) {
                AtomicReferenceArray atomicReferenceArray = v7dVar.a;
                if (v7dVar.a() != 127) {
                    if (vnbVar.b) {
                        v7d.c.incrementAndGet(v7dVar);
                    }
                    int intVolatile = ex.a.getIntVolatile(v7dVar, v7d.g) & lq7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, vnbVar);
                    v7d.b.incrementAndGet(v7dVar);
                }
            }
            vnbVar = null;
        }
        if (vnbVar != null) {
            if (!(vnbVar.b ? this.f.a(vnbVar) : this.e.a(vnbVar))) {
                throw new RejectedExecutionException(b00.k(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(cy2 cy2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = cy2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        cy2 cy2Var2 = (cy2) c;
                        int b = cy2Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = cy2Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                ey2 ey2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(ey2Var, j, j3)) {
                    return;
                } else {
                    this = ey2Var;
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
        snb snbVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            cy2 cy2Var = currentThread instanceof cy2 ? (cy2) currentThread : null;
            if (cy2Var == null || cy2Var.n != this) {
                cy2Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    cy2 cy2Var2 = (cy2) b;
                    if (cy2Var2 != cy2Var) {
                        while (cy2Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cy2Var2);
                            cy2Var2.join(10000L);
                        }
                        v7d v7dVar = cy2Var2.a;
                        u15 u15Var = this.f;
                        v7dVar.getClass();
                        snb snbVar2 = (snb) ex.a(v7d.f, v7dVar, null);
                        if (snbVar2 != null) {
                            u15Var.a(snbVar2);
                        }
                        while (true) {
                            snb b2 = v7dVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                u15Var.a(b2);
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
                if (cy2Var != null) {
                    snbVar = cy2Var.a(true);
                }
                snbVar = (snb) this.e.d();
                if (snbVar == null && (snbVar = (snb) this.f.d()) == null) {
                    break;
                }
                try {
                    snbVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (cy2Var != null) {
                cy2Var.h(dy2.e);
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
        ey2 ey2Var;
        sy5 sy5Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            cy2 cy2Var = (cy2) this.h.b((int) (2097151 & j));
            if (cy2Var == null) {
                cy2Var = null;
                ey2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = cy2Var.c();
                while (true) {
                    sy5Var = w;
                    if (c == sy5Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    cy2 cy2Var2 = (cy2) c;
                    i = cy2Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = cy2Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    ey2 ey2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(ey2Var2, j, j2 | i);
                    ey2Var = ey2Var2;
                    if (compareAndSet) {
                        cy2Var.g(sy5Var);
                    }
                    this = ey2Var;
                } else {
                    continue;
                }
            }
            if (cy2Var == null) {
                return false;
            }
            if (cy2.r.compareAndSet(cy2Var, -1, 0)) {
                LockSupport.unpark(cy2Var);
                return true;
            }
            this = ey2Var;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        hh9 hh9Var = this.h;
        int a = hh9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            cy2 cy2Var = (cy2) hh9Var.b(i6);
            if (cy2Var != null) {
                v7d v7dVar = cy2Var.a;
                v7dVar.getClass();
                Object objectVolatile = ex.a.getObjectVolatile(v7dVar, v7d.f);
                int a2 = v7dVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = cy2Var.c.ordinal();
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
                        throw new jq2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(x93.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        ls2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        ls2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        ls2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
