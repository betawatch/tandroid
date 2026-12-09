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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a03 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(a03.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(a03.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(a03.class, "_isTerminated$volatile");
    public static final sv2 w = new sv2("NOT_IN_STACK", (byte) 3);
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final g55 e;
    public final g55 f;
    public final ml9 h;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public a03(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i < 1) {
            zma.i(bh4.n(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            zma.i(k10.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            zma.i(bh4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            zma.i(js8.n(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new g55();
        this.f = new g55();
        this.h = new ml9((i + 1) << 1);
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
            yz2 yz2Var = new yz2(this, i3);
            this.h.c(i3, yz2Var);
            if (i3 != ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            int i4 = i2 + 1;
            yz2Var.start();
            return i4;
        }
    }

    public final void b(Runnable runnable, boolean z) {
        hsb ksbVar;
        zz2 zz2Var;
        lsb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof hsb) {
            ksbVar = (hsb) runnable;
            ksbVar.a = nanoTime;
            ksbVar.b = z;
        } else {
            ksbVar = new ksb(nanoTime, z, runnable);
        }
        boolean z2 = ksbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long addAndGet = z2 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        yz2 yz2Var = currentThread instanceof yz2 ? (yz2) currentThread : null;
        if (yz2Var == null || yz2Var.n != this) {
            yz2Var = null;
        }
        if (yz2Var != null && (zz2Var = yz2Var.c) != zz2.e && (ksbVar.b || zz2Var != zz2.b)) {
            yz2Var.h = true;
            lcd lcdVar = yz2Var.a;
            lcdVar.getClass();
            ksbVar = (hsb) cy.a(lcd.f, lcdVar, ksbVar);
            if (ksbVar != null) {
                AtomicReferenceArray atomicReferenceArray = lcdVar.a;
                if (lcdVar.a() != 127) {
                    if (ksbVar.b) {
                        lcd.c.incrementAndGet(lcdVar);
                    }
                    int intVolatile = cy.a.getIntVolatile(lcdVar, lcd.g) & dv7.K1;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, ksbVar);
                    lcd.b.incrementAndGet(lcdVar);
                }
            }
            ksbVar = null;
        }
        if (ksbVar != null) {
            if (!(ksbVar.b ? this.f.a(ksbVar) : this.e.a(ksbVar))) {
                throw new RejectedExecutionException(k10.k(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(yz2 yz2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = yz2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        yz2 yz2Var2 = (yz2) c;
                        int b = yz2Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = yz2Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                a03 a03Var = this;
                if (atomicLongFieldUpdater.compareAndSet(a03Var, j, j3)) {
                    return;
                } else {
                    this = a03Var;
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
        hsb hsbVar;
        if (s.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            yz2 yz2Var = currentThread instanceof yz2 ? (yz2) currentThread : null;
            if (yz2Var == null || yz2Var.n != this) {
                yz2Var = null;
            }
            synchronized (this.h) {
                i = (int) (r.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object b = this.h.b(i2);
                    b.getClass();
                    yz2 yz2Var2 = (yz2) b;
                    if (yz2Var2 != yz2Var) {
                        while (yz2Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(yz2Var2);
                            yz2Var2.join(10000L);
                        }
                        lcd lcdVar = yz2Var2.a;
                        g55 g55Var = this.f;
                        lcdVar.getClass();
                        hsb hsbVar2 = (hsb) cy.a(lcd.f, lcdVar, null);
                        if (hsbVar2 != null) {
                            g55Var.a(hsbVar2);
                        }
                        while (true) {
                            hsb b2 = lcdVar.b();
                            if (b2 == null) {
                                break;
                            } else {
                                g55Var.a(b2);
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
                if (yz2Var != null) {
                    hsbVar = yz2Var.a(true);
                }
                hsbVar = (hsb) this.e.d();
                if (hsbVar == null && (hsbVar = (hsb) this.f.d()) == null) {
                    break;
                }
                try {
                    hsbVar.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (yz2Var != null) {
                yz2Var.h(zz2.e);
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
        a03 a03Var;
        sv2 sv2Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            yz2 yz2Var = (yz2) this.h.b((int) (2097151 & j));
            if (yz2Var == null) {
                yz2Var = null;
                a03Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = yz2Var.c();
                while (true) {
                    sv2Var = w;
                    if (c == sv2Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    yz2 yz2Var2 = (yz2) c;
                    i = yz2Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = yz2Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    a03 a03Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(a03Var2, j, j2 | i);
                    a03Var = a03Var2;
                    if (compareAndSet) {
                        yz2Var.g(sv2Var);
                    }
                    this = a03Var;
                } else {
                    continue;
                }
            }
            if (yz2Var == null) {
                return false;
            }
            if (yz2.r.compareAndSet(yz2Var, -1, 0)) {
                LockSupport.unpark(yz2Var);
                return true;
            }
            this = a03Var;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ml9 ml9Var = this.h;
        int a = ml9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            yz2 yz2Var = (yz2) ml9Var.b(i6);
            if (yz2Var != null) {
                lcd lcdVar = yz2Var.a;
                lcdVar.getClass();
                Object objectVolatile = cy.a.getObjectVolatile(lcdVar, lcd.f);
                int a2 = lcdVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = yz2Var.c.ordinal();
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
                        throw new zr2();
                    }
                    i5++;
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(ub3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        lu2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        lu2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        lu2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
