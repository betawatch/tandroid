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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qz2 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(qz2.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(qz2.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(qz2.class, "_isTerminated$volatile");
    public static final mv2 w = new mv2("NOT_IN_STACK", (byte) 3);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final p75 e;
    public final p75 f;
    public final kn9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public qz2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            xha.n(sh4.p(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            xha.n(h50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            xha.n(sh4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            xha.n(nu8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new p75();
        this.f = new p75();
        this.h = new kn9((i + 1) << 1);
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
            oz2 oz2Var = new oz2(this, i3);
            this.h.c(i3, oz2Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            oz2Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        she vheVar;
        pz2 pz2Var;
        xhe.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof she) {
            vheVar = (she) runnable;
            vheVar.a = nanoTime;
            vheVar.b = z;
        } else {
            vheVar = new vhe(nanoTime, z, runnable);
        }
        boolean z2 = vheVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        oz2 oz2Var = currentThread instanceof oz2 ? (oz2) currentThread : null;
        if (oz2Var == null || oz2Var.n != this) {
            oz2Var = null;
        }
        if (oz2Var != null && (pz2Var = oz2Var.c) != pz2.e && (vheVar.b || pz2Var != pz2.b)) {
            oz2Var.h = true;
            t4g t4gVar = oz2Var.a;
            t4gVar.getClass();
            vheVar = (she) ny.a(t4g.f, t4gVar, vheVar);
            if (vheVar != null) {
                AtomicReferenceArray atomicReferenceArray = t4gVar.a;
                if (t4gVar.a() != 127) {
                    if (vheVar.b) {
                        t4g.c.incrementAndGet(t4gVar);
                    }
                    int intVolatile = ny.a.getIntVolatile(t4gVar, t4g.g) & ex7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, vheVar);
                    t4g.b.incrementAndGet(t4gVar);
                }
            }
            vheVar = null;
        }
        if (vheVar != null) {
            if (!(vheVar.b ? this.f.a(vheVar) : this.e.a(vheVar))) {
                throw new RejectedExecutionException(h50.k(new StringBuilder(), this.d, " was terminated"));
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
        she sheVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            oz2 oz2Var = currentThread instanceof oz2 ? (oz2) currentThread : null;
            if (oz2Var == null || oz2Var.n != this) {
                oz2Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    oz2 oz2Var2 = (oz2) b;
                    if (oz2Var2 != oz2Var) {
                        while (oz2Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(oz2Var2);
                            oz2Var2.join(10000L);
                        }
                        t4g t4gVar = oz2Var2.a;
                        p75 p75Var = this.f;
                        t4gVar.getClass();
                        she sheVar2 = (she) ny.a(t4g.f, t4gVar, null);
                        if (sheVar2 != null) {
                            p75Var.a(sheVar2);
                        }
                        while (true) {
                            she b2 = t4gVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                p75Var.a(b2);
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
                if (oz2Var != null) {
                    sheVar = oz2Var.a(true);
                }
                sheVar = (she) this.e.d();
                if (sheVar == null && (sheVar = (she) this.f.d()) == null) {
                    break;
                }
                try {
                    sheVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (oz2Var != null) {
                oz2Var.h(pz2.e);
            }
            n.set(this, 0L);
            r.set(this, 0L);
        }
    }

    public final void d(oz2 oz2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = oz2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        oz2 oz2Var2 = (oz2) c;
                        int b = oz2Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = oz2Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                qz2 qz2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(qz2Var, j, j3)) {
                    return;
                } else {
                    this = qz2Var;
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
        qz2 qz2Var;
        mv2 mv2Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            oz2 oz2Var = (oz2) this.h.b((int) (2097151 & j));
            if (oz2Var == null) {
                oz2Var = null;
                qz2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = oz2Var.c();
                while (true) {
                    mv2Var = w;
                    if (c == mv2Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    oz2 oz2Var2 = (oz2) c;
                    i = oz2Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = oz2Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    qz2 qz2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(qz2Var2, j, j2 | i);
                    qz2Var = qz2Var2;
                    if (compareAndSet) {
                        oz2Var.g(mv2Var);
                    }
                    this = qz2Var;
                } else {
                    continue;
                }
            }
            if (oz2Var == null) {
                return false;
            }
            if (oz2.r.compareAndSet(oz2Var, -1, 0)) {
                LockSupport.unpark(oz2Var);
                return true;
            }
            this = qz2Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        kn9 kn9Var = this.h;
        int a = kn9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            oz2 oz2Var = (oz2) kn9Var.b(i6);
            if (oz2Var != null) {
                t4g t4gVar = oz2Var.a;
                t4gVar.getClass();
                Object objectVolatile = ny.a.getObjectVolatile(t4gVar, t4g.f);
                int a2 = t4gVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = oz2Var.c.ordinal();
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
                        throw new wr2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(mb3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        eu2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        eu2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        eu2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
