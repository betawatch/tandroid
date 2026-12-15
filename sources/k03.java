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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k03 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(k03.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(k03.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(k03.class, "_isTerminated$volatile");
    public static final bl9 w = new bl9("NOT_IN_STACK", (byte) 1);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final a65 e;
    public final a65 f;
    public final nm9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public k03(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            mja.j(jo4.n(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            mja.j(o40.i(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            mja.j(jo4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            mja.j(ft8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new a65();
        this.f = new a65();
        this.h = new nm9((i + 1) << 1);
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
            i03 i03Var = new i03(this, i3);
            this.h.c(i3, i03Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            i03Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        cub fubVar;
        j03 j03Var;
        gub.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof cub) {
            fubVar = (cub) runnable;
            fubVar.a = nanoTime;
            fubVar.b = z;
        } else {
            fubVar = new fub(nanoTime, z, runnable);
        }
        boolean z2 = fubVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        i03 i03Var = currentThread instanceof i03 ? (i03) currentThread : null;
        if (i03Var == null || i03Var.n != this) {
            i03Var = null;
        }
        if (i03Var != null && (j03Var = i03Var.c) != j03.e && (fubVar.b || j03Var != j03.b)) {
            i03Var.h = true;
            jed jedVar = i03Var.a;
            jedVar.getClass();
            fubVar = (cub) cy.a(jed.f, jedVar, fubVar);
            if (fubVar != null) {
                AtomicReferenceArray atomicReferenceArray = jedVar.a;
                if (jedVar.a() != 127) {
                    if (fubVar.b) {
                        jed.c.incrementAndGet(jedVar);
                    }
                    int intVolatile = cy.a.getIntVolatile(jedVar, jed.g) & uv7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, fubVar);
                    jed.b.incrementAndGet(jedVar);
                }
            }
            fubVar = null;
        }
        if (fubVar != null) {
            if (!(fubVar.b ? this.f.a(fubVar) : this.e.a(fubVar))) {
                throw new RejectedExecutionException(o40.l(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(i03 i03Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = i03Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        i03 i03Var2 = (i03) c;
                        int b = i03Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = i03Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                k03 k03Var = this;
                if (atomicLongFieldUpdater.compareAndSet(k03Var, j, j3)) {
                    return;
                } else {
                    this = k03Var;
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
        cub cubVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            i03 i03Var = currentThread instanceof i03 ? (i03) currentThread : null;
            if (i03Var == null || i03Var.n != this) {
                i03Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    i03 i03Var2 = (i03) b;
                    if (i03Var2 != i03Var) {
                        while (i03Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(i03Var2);
                            i03Var2.join(10000L);
                        }
                        jed jedVar = i03Var2.a;
                        a65 a65Var = this.f;
                        jedVar.getClass();
                        cub cubVar2 = (cub) cy.a(jed.f, jedVar, null);
                        if (cubVar2 != null) {
                            a65Var.a(cubVar2);
                        }
                        while (true) {
                            cub b2 = jedVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                a65Var.a(b2);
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
                if (i03Var != null) {
                    cubVar = i03Var.a(true);
                }
                cubVar = (cub) this.e.d();
                if (cubVar == null && (cubVar = (cub) this.f.d()) == null) {
                    break;
                }
                try {
                    cubVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (i03Var != null) {
                i03Var.h(j03.e);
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
        k03 k03Var;
        bl9 bl9Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            i03 i03Var = (i03) this.h.b((int) (2097151 & j));
            if (i03Var == null) {
                i03Var = null;
                k03Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = i03Var.c();
                while (true) {
                    bl9Var = w;
                    if (c == bl9Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    i03 i03Var2 = (i03) c;
                    i = i03Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = i03Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    k03 k03Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(k03Var2, j, j2 | i);
                    k03Var = k03Var2;
                    if (compareAndSet) {
                        i03Var.g(bl9Var);
                    }
                    this = k03Var;
                } else {
                    continue;
                }
            }
            if (i03Var == null) {
                return false;
            }
            if (i03.r.compareAndSet(i03Var, -1, 0)) {
                LockSupport.unpark(i03Var);
                return true;
            }
            this = k03Var;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        nm9 nm9Var = this.h;
        int a = nm9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            i03 i03Var = (i03) nm9Var.b(i6);
            if (i03Var != null) {
                jed jedVar = i03Var.a;
                jedVar.getClass();
                Object objectVolatile = cy.a.getObjectVolatile(jedVar, jed.f);
                int a2 = jedVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = i03Var.c.ordinal();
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
                        throw new ks2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(gc3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        zu2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        zu2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        zu2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
