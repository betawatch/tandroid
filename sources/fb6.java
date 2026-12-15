// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fb6 extends g03 implements rg3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(fb6.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = cy.a.objectFieldOffset(fb6.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ rg3 c;
    public final g03 d;
    public final int e;
    public final sk6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public fb6(g03 g03Var, int i) {
        rg3 rg3Var = g03Var instanceof rg3 ? (rg3) g03Var : null;
        this.c = rg3Var == null ? xd3.a : rg3Var;
        this.d = g03Var;
        this.e = i;
        this.f = new sk6();
        this.h = new Object();
    }

    @Override // rg3
    public final es3 a(long j, z2c z2cVar, d03 d03Var) {
        return this.c.a(j, z2cVar, d03Var);
    }

    @Override // rg3
    public final void b(long j, jc1 jc1Var) {
        this.c.b(j, jc1Var);
    }

    @Override // g03
    public final void c(d03 d03Var, Runnable runnable) {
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
                    this.d.c(this, new p1e((Object) this, (Object) f, false, (byte) 6));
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

    @Override // g03
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
