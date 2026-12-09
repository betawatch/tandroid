// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ga6 extends wz2 implements fg3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(ga6.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = cy.a.objectFieldOffset(ga6.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ fg3 c;
    public final wz2 d;
    public final int e;
    public final sj6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public ga6(wz2 wz2Var, int i) {
        fg3 fg3Var = wz2Var instanceof fg3 ? (fg3) wz2Var : null;
        this.c = fg3Var == null ? ld3.a : fg3Var;
        this.d = wz2Var;
        this.e = i;
        this.f = new sj6();
        this.h = new Object();
    }

    @Override // fg3
    public final or3 a(long j, b1c b1cVar, tz2 tz2Var) {
        return this.c.a(j, b1cVar, tz2Var);
    }

    @Override // fg3
    public final void b(long j, gc1 gc1Var) {
        this.c.b(j, gc1Var);
    }

    @Override // wz2
    public final void c(tz2 tz2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = cy.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new qzd((Object) this, (Object) f, false, (byte) 6));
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

    @Override // wz2
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
