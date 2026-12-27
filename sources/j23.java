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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j23 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(j23.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(j23.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(j23.class, "_isTerminated$volatile");
    public static final dy2 w = new dy2("NOT_IN_STACK", (byte) 3);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final rb5 e;
    public final rb5 f;
    public final xu9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public j23(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            oga.p(kl4.p(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            oga.p(w50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            oga.p(kl4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            oga.p(g19.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new rb5();
        this.f = new rb5();
        this.h = new xu9((i + 1) << 1);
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
            h23 h23Var = new h23(this, i3);
            this.h.c(i3, h23Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            h23Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        jnd mndVar;
        i23 i23Var;
        nnd.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof jnd) {
            mndVar = (jnd) runnable;
            mndVar.a = nanoTime;
            mndVar.b = z;
        } else {
            mndVar = new mnd(nanoTime, z, runnable);
        }
        boolean z2 = mndVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        h23 h23Var = currentThread instanceof h23 ? (h23) currentThread : null;
        if (h23Var == null || h23Var.n != this) {
            h23Var = null;
        }
        if (h23Var != null && (i23Var = h23Var.c) != i23.e && (mndVar.b || i23Var != i23.b)) {
            h23Var.h = true;
            oaf oafVar = h23Var.a;
            oafVar.getClass();
            mndVar = (jnd) cz.a(oaf.f, oafVar, mndVar);
            if (mndVar != null) {
                AtomicReferenceArray atomicReferenceArray = oafVar.a;
                if (oafVar.a() != 127) {
                    if (mndVar.b) {
                        oaf.c.incrementAndGet(oafVar);
                    }
                    int intVolatile = cz.a.getIntVolatile(oafVar, oaf.g) & e38.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, mndVar);
                    oaf.b.incrementAndGet(oafVar);
                }
            }
            mndVar = null;
        }
        if (mndVar != null) {
            if (!(mndVar.b ? this.f.a(mndVar) : this.e.a(mndVar))) {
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
        jnd jndVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            h23 h23Var = currentThread instanceof h23 ? (h23) currentThread : null;
            if (h23Var == null || h23Var.n != this) {
                h23Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    h23 h23Var2 = (h23) b;
                    if (h23Var2 != h23Var) {
                        while (h23Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(h23Var2);
                            h23Var2.join(10000L);
                        }
                        oaf oafVar = h23Var2.a;
                        rb5 rb5Var = this.f;
                        oafVar.getClass();
                        jnd jndVar2 = (jnd) cz.a(oaf.f, oafVar, null);
                        if (jndVar2 != null) {
                            rb5Var.a(jndVar2);
                        }
                        while (true) {
                            jnd b2 = oafVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                rb5Var.a(b2);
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
                if (h23Var != null) {
                    jndVar = h23Var.a(true);
                }
                jndVar = (jnd) this.e.d();
                if (jndVar == null && (jndVar = (jnd) this.f.d()) == null) {
                    break;
                }
                try {
                    jndVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (h23Var != null) {
                h23Var.h(i23.e);
            }
            n.set(this, 0L);
            r.set(this, 0L);
        }
    }

    public final void d(h23 h23Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = h23Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        h23 h23Var2 = (h23) c;
                        int b = h23Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = h23Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                j23 j23Var = this;
                if (atomicLongFieldUpdater.compareAndSet(j23Var, j, j3)) {
                    return;
                } else {
                    this = j23Var;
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
        j23 j23Var;
        dy2 dy2Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            h23 h23Var = (h23) this.h.b((int) (2097151 & j));
            if (h23Var == null) {
                h23Var = null;
                j23Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = h23Var.c();
                while (true) {
                    dy2Var = w;
                    if (c == dy2Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    h23 h23Var2 = (h23) c;
                    i = h23Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = h23Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    j23 j23Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(j23Var2, j, j2 | i);
                    j23Var = j23Var2;
                    if (compareAndSet) {
                        h23Var.g(dy2Var);
                    }
                    this = j23Var;
                } else {
                    continue;
                }
            }
            if (h23Var == null) {
                return false;
            }
            if (h23.r.compareAndSet(h23Var, -1, 0)) {
                LockSupport.unpark(h23Var);
                return true;
            }
            this = j23Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        xu9 xu9Var = this.h;
        int a = xu9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            h23 h23Var = (h23) xu9Var.b(i6);
            if (h23Var != null) {
                oaf oafVar = h23Var.a;
                oafVar.getClass();
                Object objectVolatile = cz.a.getObjectVolatile(oafVar, oaf.f);
                int a2 = oafVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = h23Var.c.ordinal();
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
                        throw new ku2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(ie3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        sw2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        sw2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        sw2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
