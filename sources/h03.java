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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h03 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(h03.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(h03.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(h03.class, "_isTerminated$volatile");
    public static final kf3 w = new kf3("NOT_IN_STACK", (byte) 2);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final j65 e;
    public final j65 f;
    public final ko9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public h03(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            ila.j(ho4.n(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            ila.j(o40.i(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            ila.j(ho4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            ila.j(vu8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new j65();
        this.f = new j65();
        this.h = new ko9((i + 1) << 1);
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
            f03 f03Var = new f03(this, i3);
            this.h.c(i3, f03Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            f03Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        jwb mwbVar;
        g03 g03Var;
        nwb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof jwb) {
            mwbVar = (jwb) runnable;
            mwbVar.a = nanoTime;
            mwbVar.b = z;
        } else {
            mwbVar = new mwb(nanoTime, z, runnable);
        }
        boolean z2 = mwbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        f03 f03Var = currentThread instanceof f03 ? (f03) currentThread : null;
        if (f03Var == null || f03Var.n != this) {
            f03Var = null;
        }
        if (f03Var != null && (g03Var = f03Var.c) != g03.e && (mwbVar.b || g03Var != g03.b)) {
            f03Var.h = true;
            thd thdVar = f03Var.a;
            thdVar.getClass();
            mwbVar = (jwb) cy.a(thd.f, thdVar, mwbVar);
            if (mwbVar != null) {
                AtomicReferenceArray atomicReferenceArray = thdVar.a;
                if (thdVar.a() != 127) {
                    if (mwbVar.b) {
                        thd.c.incrementAndGet(thdVar);
                    }
                    int intVolatile = cy.a.getIntVolatile(thdVar, thd.g) & xw7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, mwbVar);
                    thd.b.incrementAndGet(thdVar);
                }
            }
            mwbVar = null;
        }
        if (mwbVar != null) {
            if (!(mwbVar.b ? this.f.a(mwbVar) : this.e.a(mwbVar))) {
                throw new RejectedExecutionException(o40.l(new StringBuilder(), this.d, " was terminated"));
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
        jwb jwbVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            f03 f03Var = currentThread instanceof f03 ? (f03) currentThread : null;
            if (f03Var == null || f03Var.n != this) {
                f03Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    f03 f03Var2 = (f03) b;
                    if (f03Var2 != f03Var) {
                        while (f03Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(f03Var2);
                            f03Var2.join(10000L);
                        }
                        thd thdVar = f03Var2.a;
                        j65 j65Var = this.f;
                        thdVar.getClass();
                        jwb jwbVar2 = (jwb) cy.a(thd.f, thdVar, null);
                        if (jwbVar2 != null) {
                            j65Var.a(jwbVar2);
                        }
                        while (true) {
                            jwb b2 = thdVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                j65Var.a(b2);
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
                if (f03Var != null) {
                    jwbVar = f03Var.a(true);
                }
                jwbVar = (jwb) this.e.d();
                if (jwbVar == null && (jwbVar = (jwb) this.f.d()) == null) {
                    break;
                }
                try {
                    jwbVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (f03Var != null) {
                f03Var.h(g03.e);
            }
            n.set(this, 0L);
            r.set(this, 0L);
        }
    }

    public final void d(f03 f03Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = f03Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        f03 f03Var2 = (f03) c;
                        int b = f03Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = f03Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                h03 h03Var = this;
                if (atomicLongFieldUpdater.compareAndSet(h03Var, j, j3)) {
                    return;
                } else {
                    this = h03Var;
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
        h03 h03Var;
        kf3 kf3Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            f03 f03Var = (f03) this.h.b((int) (2097151 & j));
            if (f03Var == null) {
                f03Var = null;
                h03Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = f03Var.c();
                while (true) {
                    kf3Var = w;
                    if (c == kf3Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    f03 f03Var2 = (f03) c;
                    i = f03Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = f03Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    h03 h03Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(h03Var2, j, j2 | i);
                    h03Var = h03Var2;
                    if (compareAndSet) {
                        f03Var.g(kf3Var);
                    }
                    this = h03Var;
                } else {
                    continue;
                }
            }
            if (f03Var == null) {
                return false;
            }
            if (f03.r.compareAndSet(f03Var, -1, 0)) {
                LockSupport.unpark(f03Var);
                return true;
            }
            this = h03Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ko9 ko9Var = this.h;
        int a = ko9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            f03 f03Var = (f03) ko9Var.b(i6);
            if (f03Var != null) {
                thd thdVar = f03Var.a;
                thdVar.getClass();
                Object objectVolatile = cy.a.getObjectVolatile(thdVar, thd.f);
                int a2 = thdVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = f03Var.c.ordinal();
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
                        throw new is2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(bc3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        xu2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        xu2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        xu2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
