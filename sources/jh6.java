// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jh6 extends e23 implements ak3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(jh6.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = cz.a.objectFieldOffset(jh6.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ ak3 c;
    public final e23 d;
    public final int e;
    public final xq6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public jh6(e23 e23Var, int i) {
        ak3 ak3Var = e23Var instanceof ak3 ? (ak3) e23Var : null;
        this.c = ak3Var == null ? mg3.a : ak3Var;
        this.d = e23Var;
        this.e = i;
        this.f = new xq6();
        this.h = new Object();
    }

    @Override // ak3
    public final tv3 a(long j, evd evdVar, b23 b23Var) {
        return this.c.a(j, evdVar, b23Var);
    }

    @Override // ak3
    public final void b(long j, sd1 sd1Var) {
        this.c.b(j, sd1Var);
    }

    @Override // e23
    public final void d(b23 b23Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = cz.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable i = i();
                if (i != null) {
                    this.d.d(this, new dwf(this, i, false, (byte) 6));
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

    @Override // e23
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
