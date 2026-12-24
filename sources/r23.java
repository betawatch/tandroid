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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r23 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(r23.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(r23.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(r23.class, "_isTerminated$volatile");
    public static final e36 w = new e36("NOT_IN_STACK", (byte) 2);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final xb5 e;
    public final xb5 f;
    public final cv9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public r23(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            vga.n(rl4.p(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            vga.n(y50.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            vga.n(rl4.p(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            vga.n(j19.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new xb5();
        this.f = new xb5();
        this.h = new cv9((i + 1) << 1);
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
            p23 p23Var = new p23(this, i3);
            this.h.c(i3, p23Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            p23Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        e4c h4cVar;
        q23 q23Var;
        i4c.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof e4c) {
            h4cVar = (e4c) runnable;
            h4cVar.a = nanoTime;
            h4cVar.b = z;
        } else {
            h4cVar = new h4c(nanoTime, z, runnable);
        }
        boolean z2 = h4cVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        p23 p23Var = currentThread instanceof p23 ? (p23) currentThread : null;
        if (p23Var == null || p23Var.n != this) {
            p23Var = null;
        }
        if (p23Var != null && (q23Var = p23Var.c) != q23.e && (h4cVar.b || q23Var != q23.b)) {
            p23Var.h = true;
            jrd jrdVar = p23Var.a;
            jrdVar.getClass();
            h4cVar = (e4c) ez.a(jrd.f, jrdVar, h4cVar);
            if (h4cVar != null) {
                AtomicReferenceArray atomicReferenceArray = jrdVar.a;
                if (jrdVar.a() != 127) {
                    if (h4cVar.b) {
                        jrd.c.incrementAndGet(jrdVar);
                    }
                    int intVolatile = ez.a.getIntVolatile(jrdVar, jrd.g) & j38.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, h4cVar);
                    jrd.b.incrementAndGet(jrdVar);
                }
            }
            h4cVar = null;
        }
        if (h4cVar != null) {
            if (!(h4cVar.b ? this.f.a(h4cVar) : this.e.a(h4cVar))) {
                throw new RejectedExecutionException(y50.k(new StringBuilder(), this.d, " was terminated"));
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
        e4c e4cVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            p23 p23Var = currentThread instanceof p23 ? (p23) currentThread : null;
            if (p23Var == null || p23Var.n != this) {
                p23Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    p23 p23Var2 = (p23) b;
                    if (p23Var2 != p23Var) {
                        while (p23Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(p23Var2);
                            p23Var2.join(10000L);
                        }
                        jrd jrdVar = p23Var2.a;
                        xb5 xb5Var = this.f;
                        jrdVar.getClass();
                        e4c e4cVar2 = (e4c) ez.a(jrd.f, jrdVar, null);
                        if (e4cVar2 != null) {
                            xb5Var.a(e4cVar2);
                        }
                        while (true) {
                            e4c b2 = jrdVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                xb5Var.a(b2);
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
                if (p23Var != null) {
                    e4cVar = p23Var.a(true);
                }
                e4cVar = (e4c) this.e.d();
                if (e4cVar == null && (e4cVar = (e4c) this.f.d()) == null) {
                    break;
                }
                try {
                    e4cVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (p23Var != null) {
                p23Var.h(q23.e);
            }
            n.set(this, 0L);
            r.set(this, 0L);
        }
    }

    public final void d(p23 p23Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = p23Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        p23 p23Var2 = (p23) c;
                        int b = p23Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = p23Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                r23 r23Var = this;
                if (atomicLongFieldUpdater.compareAndSet(r23Var, j, j3)) {
                    return;
                } else {
                    this = r23Var;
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
        r23 r23Var;
        e36 e36Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            p23 p23Var = (p23) this.h.b((int) (2097151 & j));
            if (p23Var == null) {
                p23Var = null;
                r23Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = p23Var.c();
                while (true) {
                    e36Var = w;
                    if (c == e36Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    p23 p23Var2 = (p23) c;
                    i = p23Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = p23Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    r23 r23Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(r23Var2, j, j2 | i);
                    r23Var = r23Var2;
                    if (compareAndSet) {
                        p23Var.g(e36Var);
                    }
                    this = r23Var;
                } else {
                    continue;
                }
            }
            if (p23Var == null) {
                return false;
            }
            if (p23.r.compareAndSet(p23Var, -1, 0)) {
                LockSupport.unpark(p23Var);
                return true;
            }
            this = r23Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        cv9 cv9Var = this.h;
        int a = cv9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            p23 p23Var = (p23) cv9Var.b(i6);
            if (p23Var != null) {
                jrd jrdVar = p23Var.a;
                jrdVar.getClass();
                Object objectVolatile = ez.a.getObjectVolatile(jrdVar, jrd.f);
                int a2 = jrdVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = p23Var.c.ordinal();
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
                        throw new su2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(qe3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        ax2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        ax2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        ax2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
