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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bx2 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(bx2.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(bx2.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(bx2.class, "_isTerminated$volatile");
    public static final za4 w = new za4("NOT_IN_STACK", (byte) 2);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final z25 e;
    public final z25 f;
    public final ce9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public bx2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            d7a.n(vd4.q(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            d7a.n(b50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            d7a.n(vd4.q(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            d7a.n(qm8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new z25();
        this.f = new z25();
        this.h = new ce9((i + 1) << 1);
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
            zw2 zw2Var = new zw2(this, i3);
            this.h.c(i3, zw2Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            zw2Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        are dreVar;
        ax2 ax2Var;
        ere.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof are) {
            dreVar = (are) runnable;
            dreVar.a = nanoTime;
            dreVar.b = z;
        } else {
            dreVar = new dre(nanoTime, z, runnable);
        }
        boolean z2 = dreVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        zw2 zw2Var = currentThread instanceof zw2 ? (zw2) currentThread : null;
        if (zw2Var == null || zw2Var.n != this) {
            zw2Var = null;
        }
        if (zw2Var != null && (ax2Var = zw2Var.c) != ax2.e && (dreVar.b || ax2Var != ax2.b)) {
            zw2Var.h = true;
            fcg fcgVar = zw2Var.a;
            fcgVar.getClass();
            dreVar = (are) iy.a(fcg.f, fcgVar, dreVar);
            if (dreVar != null) {
                AtomicReferenceArray atomicReferenceArray = fcgVar.a;
                if (fcgVar.a() != 127) {
                    if (dreVar.b) {
                        fcg.c.incrementAndGet(fcgVar);
                    }
                    int intVolatile = iy.a.getIntVolatile(fcgVar, fcg.g) & jq7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, dreVar);
                    fcg.b.incrementAndGet(fcgVar);
                }
            }
            dreVar = null;
        }
        if (dreVar != null) {
            if (!(dreVar.b ? this.f.a(dreVar) : this.e.a(dreVar))) {
                throw new RejectedExecutionException(b50.k(new StringBuilder(), this.d, " was terminated"));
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
        are areVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            zw2 zw2Var = currentThread instanceof zw2 ? (zw2) currentThread : null;
            if (zw2Var == null || zw2Var.n != this) {
                zw2Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    zw2 zw2Var2 = (zw2) b;
                    if (zw2Var2 != zw2Var) {
                        while (zw2Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(zw2Var2);
                            zw2Var2.join(10000L);
                        }
                        fcg fcgVar = zw2Var2.a;
                        z25 z25Var = this.f;
                        fcgVar.getClass();
                        are areVar2 = (are) iy.a(fcg.f, fcgVar, null);
                        if (areVar2 != null) {
                            z25Var.a(areVar2);
                        }
                        while (true) {
                            are b2 = fcgVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                z25Var.a(b2);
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
                if (zw2Var != null) {
                    areVar = zw2Var.a(true);
                }
                areVar = (are) this.e.d();
                if (areVar == null && (areVar = (are) this.f.d()) == null) {
                    break;
                }
                try {
                    areVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (zw2Var != null) {
                zw2Var.h(ax2.e);
            }
            n.set(this, 0L);
            r.set(this, 0L);
        }
    }

    public final void d(zw2 zw2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = zw2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        zw2 zw2Var2 = (zw2) c;
                        int b = zw2Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = zw2Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                bx2 bx2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(bx2Var, j, j3)) {
                    return;
                } else {
                    this = bx2Var;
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
        bx2 bx2Var;
        za4 za4Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            zw2 zw2Var = (zw2) this.h.b((int) (2097151 & j));
            if (zw2Var == null) {
                zw2Var = null;
                bx2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = zw2Var.c();
                while (true) {
                    za4Var = w;
                    if (c == za4Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    zw2 zw2Var2 = (zw2) c;
                    i = zw2Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = zw2Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    bx2 bx2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(bx2Var2, j, j2 | i);
                    bx2Var = bx2Var2;
                    if (compareAndSet) {
                        zw2Var.g(za4Var);
                    }
                    this = bx2Var;
                } else {
                    continue;
                }
            }
            if (zw2Var == null) {
                return false;
            }
            if (zw2.r.compareAndSet(zw2Var, -1, 0)) {
                LockSupport.unpark(zw2Var);
                return true;
            }
            this = bx2Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ce9 ce9Var = this.h;
        int a = ce9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            zw2 zw2Var = (zw2) ce9Var.b(i6);
            if (zw2Var != null) {
                fcg fcgVar = zw2Var.a;
                fcgVar.getClass();
                Object objectVolatile = iy.a.getObjectVolatile(fcgVar, fcg.f);
                int a2 = fcgVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = zw2Var.c.ordinal();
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
                        throw new kp2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(s83.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        sr2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        sr2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        sr2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
