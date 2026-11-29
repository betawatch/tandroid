// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class k66 extends vy2 implements ff3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(k66.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = fy.a.objectFieldOffset(k66.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ ff3 c;
    public final vy2 d;
    public final int e;
    public final vf6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public k66(vy2 vy2Var, int i) {
        ff3 ff3Var = vy2Var instanceof ff3 ? (ff3) vy2Var : null;
        this.c = ff3Var == null ? jc3.a : ff3Var;
        this.d = vy2Var;
        this.e = i;
        this.f = new vf6();
        this.h = new Object();
    }

    @Override // ff3
    public final lq3 a(long j, pvb pvbVar, sy2 sy2Var) {
        return this.c.a(j, pvbVar, sy2Var);
    }

    @Override // ff3
    public final void b(long j, xb1 xb1Var) {
        this.c.b(j, xb1Var);
    }

    @Override // vy2
    public final void c(sy2 sy2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = fy.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new ttd((Object) this, (Object) f, false, (byte) 6));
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

    @Override // vy2
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
