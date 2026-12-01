// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class p76 extends ty2 implements cf3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(p76.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = dx.a.objectFieldOffset(p76.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ cf3 c;
    public final ty2 d;
    public final int e;
    public final ch6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public p76(ty2 ty2Var, int i) {
        cf3 cf3Var = ty2Var instanceof cf3 ? (cf3) ty2Var : null;
        this.c = cf3Var == null ? hc3.a : cf3Var;
        this.d = ty2Var;
        this.e = i;
        this.f = new ch6();
        this.h = new Object();
    }

    @Override // cf3
    public final kq3 a(long j, sxb sxbVar, qy2 qy2Var) {
        return this.c.a(j, sxbVar, qy2Var);
    }

    @Override // cf3
    public final void b(long j, jb1 jb1Var) {
        this.c.b(j, jb1Var);
    }

    @Override // ty2
    public final void c(qy2 qy2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = dx.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new ewd((Object) this, (Object) f, false, (byte) 6));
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

    @Override // ty2
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
