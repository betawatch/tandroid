// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sh6 extends n23 implements kk3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(sh6.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = ez.a.objectFieldOffset(sh6.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ kk3 c;
    public final n23 d;
    public final int e;
    public final gr6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public sh6(n23 n23Var, int i) {
        kk3 kk3Var = n23Var instanceof kk3 ? (kk3) n23Var : null;
        this.c = kk3Var == null ? vg3.a : kk3Var;
        this.d = n23Var;
        this.e = i;
        this.f = new gr6();
        this.h = new Object();
    }

    @Override // kk3
    public final aw3 a(long j, ndc ndcVar, k23 k23Var) {
        return this.c.a(j, ndcVar, k23Var);
    }

    @Override // kk3
    public final void b(long j, zd1 zd1Var) {
        this.c.b(j, zd1Var);
    }

    @Override // n23
    public final void d(k23 k23Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = ez.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable i = i();
                if (i != null) {
                    this.d.d(this, new mee(this, i, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable i() {
        while (true) {
            Runnable runnable = (Runnable) this.f.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.h) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // n23
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
