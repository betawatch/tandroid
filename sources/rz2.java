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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rz2 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(rz2.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(rz2.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(rz2.class, "_isTerminated$volatile");
    public static final ju5 w = new ju5("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final n35 e;
    public final n35 f;
    public final bj9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public rz2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            cqa.h(en4.n(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            cqa.h(a10.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            cqa.h(en4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            cqa.h(op8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new n35();
        this.f = new n35();
        this.h = new bj9((i + 1) << 1);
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
            pz2 pz2Var = new pz2(this, i3);
            this.h.c(i3, pz2Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            pz2Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        spb vpbVar;
        qz2 qz2Var;
        wpb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof spb) {
            vpbVar = (spb) runnable;
            vpbVar.a = nanoTime;
            vpbVar.b = z;
        } else {
            vpbVar = new vpb(nanoTime, z, runnable);
        }
        boolean z2 = vpbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        pz2 pz2Var = currentThread instanceof pz2 ? (pz2) currentThread : null;
        if (pz2Var == null || pz2Var.n != this) {
            pz2Var = null;
        }
        if (pz2Var != null && (qz2Var = pz2Var.c) != qz2.e && (vpbVar.b || qz2Var != qz2.b)) {
            pz2Var.h = true;
            x9d x9dVar = pz2Var.a;
            x9dVar.getClass();
            vpbVar = (spb) rx.a(x9d.f, x9dVar, vpbVar);
            if (vpbVar != null) {
                AtomicReferenceArray atomicReferenceArray = x9dVar.a;
                if (x9dVar.a() != 127) {
                    if (vpbVar.b) {
                        x9d.c.incrementAndGet(x9dVar);
                    }
                    int intVolatile = rx.a.getIntVolatile(x9dVar, x9d.g) & es7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, vpbVar);
                    x9d.b.incrementAndGet(x9dVar);
                }
            }
            vpbVar = null;
        }
        if (vpbVar != null) {
            if (!(vpbVar.b ? this.f.a(vpbVar) : this.e.a(vpbVar))) {
                throw new RejectedExecutionException(a10.k(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(pz2 pz2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = pz2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        pz2 pz2Var2 = (pz2) c;
                        int b = pz2Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = pz2Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                rz2 rz2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(rz2Var, j, j3)) {
                    return;
                } else {
                    this = rz2Var;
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
        spb spbVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            pz2 pz2Var = currentThread instanceof pz2 ? (pz2) currentThread : null;
            if (pz2Var == null || pz2Var.n != this) {
                pz2Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    pz2 pz2Var2 = (pz2) b;
                    if (pz2Var2 != pz2Var) {
                        while (pz2Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(pz2Var2);
                            pz2Var2.join(10000L);
                        }
                        x9d x9dVar = pz2Var2.a;
                        n35 n35Var = this.f;
                        x9dVar.getClass();
                        spb spbVar2 = (spb) rx.a(x9d.f, x9dVar, null);
                        if (spbVar2 != null) {
                            n35Var.a(spbVar2);
                        }
                        while (true) {
                            spb b2 = x9dVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                n35Var.a(b2);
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
                if (pz2Var != null) {
                    spbVar = pz2Var.a(true);
                }
                spbVar = (spb) this.e.d();
                if (spbVar == null && (spbVar = (spb) this.f.d()) == null) {
                    break;
                }
                try {
                    spbVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (pz2Var != null) {
                pz2Var.h(qz2.e);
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
        rz2 rz2Var;
        ju5 ju5Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            pz2 pz2Var = (pz2) this.h.b((int) (2097151 & j));
            if (pz2Var == null) {
                pz2Var = null;
                rz2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = pz2Var.c();
                while (true) {
                    ju5Var = w;
                    if (c == ju5Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    pz2 pz2Var2 = (pz2) c;
                    i = pz2Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = pz2Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    rz2 rz2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(rz2Var2, j, j2 | i);
                    rz2Var = rz2Var2;
                    if (compareAndSet) {
                        pz2Var.g(ju5Var);
                    }
                    this = rz2Var;
                } else {
                    continue;
                }
            }
            if (pz2Var == null) {
                return false;
            }
            if (pz2.r.compareAndSet(pz2Var, -1, 0)) {
                LockSupport.unpark(pz2Var);
                return true;
            }
            this = rz2Var;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        bj9 bj9Var = this.h;
        int a = bj9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            pz2 pz2Var = (pz2) bj9Var.b(i6);
            if (pz2Var != null) {
                x9d x9dVar = pz2Var.a;
                x9dVar.getClass();
                Object objectVolatile = rx.a.getObjectVolatile(x9dVar, x9d.f);
                int a2 = x9dVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = pz2Var.c.ordinal();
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
                        throw new qr2();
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
        zt2.w(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        zt2.w(sb4, i2, ", parked = ", i3, ", dormant = ");
        zt2.w(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
