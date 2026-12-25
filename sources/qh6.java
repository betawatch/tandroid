// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qh6 extends l23 implements ik3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(qh6.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = ez.a.objectFieldOffset(qh6.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ ik3 c;
    public final l23 d;
    public final int e;
    public final dr6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public qh6(l23 l23Var, int i) {
        ik3 ik3Var = l23Var instanceof ik3 ? (ik3) l23Var : null;
        this.c = ik3Var == null ? tg3.a : ik3Var;
        this.d = l23Var;
        this.e = i;
        this.f = new dr6();
        this.h = new Object();
    }

    @Override // ik3
    public final yv3 a(long j, dcc dccVar, i23 i23Var) {
        return this.c.a(j, dccVar, i23Var);
    }

    @Override // ik3
    public final void b(long j, xd1 xd1Var) {
        this.c.b(j, xd1Var);
    }

    @Override // l23
    public final void d(i23 i23Var, Runnable runnable) {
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
                    this.d.d(this, new dde(this, i, false, (byte) 6));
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

    @Override // l23
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
