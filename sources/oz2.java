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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oz2 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(oz2.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(oz2.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(oz2.class, "_isTerminated$volatile");
    public static final lv2 w = new lv2("NOT_IN_STACK", (byte) 3);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final o75 e;
    public final o75 f;
    public final rl9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public oz2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            t6a.o(rh4.p(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            t6a.o(h50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            t6a.o(rh4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            t6a.o(vs8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new o75();
        this.f = new o75();
        this.h = new rl9((i + 1) << 1);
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
            mz2 mz2Var = new mz2(this, i3);
            this.h.c(i3, mz2Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            mz2Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        wee zeeVar;
        nz2 nz2Var;
        bfe.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof wee) {
            zeeVar = (wee) runnable;
            zeeVar.a = nanoTime;
            zeeVar.b = z;
        } else {
            zeeVar = new zee(nanoTime, z, runnable);
        }
        boolean z2 = zeeVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        mz2 mz2Var = currentThread instanceof mz2 ? (mz2) currentThread : null;
        if (mz2Var == null || mz2Var.n != this) {
            mz2Var = null;
        }
        if (mz2Var != null && (nz2Var = mz2Var.c) != nz2.e && (zeeVar.b || nz2Var != nz2.b)) {
            mz2Var.h = true;
            y0g y0gVar = mz2Var.a;
            y0gVar.getClass();
            zeeVar = (wee) ny.a(y0g.f, y0gVar, zeeVar);
            if (zeeVar != null) {
                AtomicReferenceArray atomicReferenceArray = y0gVar.a;
                if (y0gVar.a() != 127) {
                    if (zeeVar.b) {
                        y0g.c.incrementAndGet(y0gVar);
                    }
                    int intVolatile = ny.a.getIntVolatile(y0gVar, y0g.g) & yv7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, zeeVar);
                    y0g.b.incrementAndGet(y0gVar);
                }
            }
            zeeVar = null;
        }
        if (zeeVar != null) {
            if (!(zeeVar.b ? this.f.a(zeeVar) : this.e.a(zeeVar))) {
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
        wee weeVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            mz2 mz2Var = currentThread instanceof mz2 ? (mz2) currentThread : null;
            if (mz2Var == null || mz2Var.n != this) {
                mz2Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    mz2 mz2Var2 = (mz2) b;
                    if (mz2Var2 != mz2Var) {
                        while (mz2Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(mz2Var2);
                            mz2Var2.join(10000L);
                        }
                        y0g y0gVar = mz2Var2.a;
                        o75 o75Var = this.f;
                        y0gVar.getClass();
                        wee weeVar2 = (wee) ny.a(y0g.f, y0gVar, null);
                        if (weeVar2 != null) {
                            o75Var.a(weeVar2);
                        }
                        while (true) {
                            wee b2 = y0gVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                o75Var.a(b2);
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
                if (mz2Var != null) {
                    weeVar = mz2Var.a(true);
                }
                weeVar = (wee) this.e.d();
                if (weeVar == null && (weeVar = (wee) this.f.d()) == null) {
                    break;
                }
                try {
                    weeVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (mz2Var != null) {
                mz2Var.h(nz2.e);
            }
            n.set(this, 0L);
            r.set(this, 0L);
        }
    }

    public final void d(mz2 mz2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = mz2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        mz2 mz2Var2 = (mz2) c;
                        int b = mz2Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = mz2Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                oz2 oz2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(oz2Var, j, j3)) {
                    return;
                } else {
                    this = oz2Var;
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
        oz2 oz2Var;
        lv2 lv2Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            mz2 mz2Var = (mz2) this.h.b((int) (2097151 & j));
            if (mz2Var == null) {
                mz2Var = null;
                oz2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = mz2Var.c();
                while (true) {
                    lv2Var = w;
                    if (c == lv2Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    mz2 mz2Var2 = (mz2) c;
                    i = mz2Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = mz2Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    oz2 oz2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(oz2Var2, j, j2 | i);
                    oz2Var = oz2Var2;
                    if (compareAndSet) {
                        mz2Var.g(lv2Var);
                    }
                    this = oz2Var;
                } else {
                    continue;
                }
            }
            if (mz2Var == null) {
                return false;
            }
            if (mz2.r.compareAndSet(mz2Var, -1, 0)) {
                LockSupport.unpark(mz2Var);
                return true;
            }
            this = oz2Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        rl9 rl9Var = this.h;
        int a = rl9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            mz2 mz2Var = (mz2) rl9Var.b(i6);
            if (mz2Var != null) {
                y0g y0gVar = mz2Var.a;
                y0gVar.getClass();
                Object objectVolatile = ny.a.getObjectVolatile(y0gVar, y0g.f);
                int a2 = y0gVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = mz2Var.c.ordinal();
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
                        throw new vr2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(lb3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        du2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        du2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        du2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
