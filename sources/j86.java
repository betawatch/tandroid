// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j86 extends mz2 implements vf3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(j86.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = qx.a.objectFieldOffset(j86.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ vf3 c;
    public final mz2 d;
    public final int e;
    public final wh6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public j86(mz2 mz2Var, int i) {
        vf3 vf3Var = mz2Var instanceof vf3 ? (vf3) mz2Var : null;
        this.c = vf3Var == null ? ad3.a : vf3Var;
        this.d = mz2Var;
        this.e = i;
        this.f = new wh6();
        this.h = new Object();
    }

    @Override // vf3
    public final fr3 a(long j, kyb kybVar, jz2 jz2Var) {
        return this.c.a(j, kybVar, jz2Var);
    }

    @Override // vf3
    public final void b(long j, vb1 vb1Var) {
        this.c.b(j, vb1Var);
    }

    @Override // mz2
    public final void c(jz2 jz2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = qx.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new cxd((Object) this, (Object) f, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable f() {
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

    @Override // mz2
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
