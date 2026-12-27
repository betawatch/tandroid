// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lh6 extends f23 implements bk3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(lh6.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = cz.a.objectFieldOffset(lh6.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ bk3 c;
    public final f23 d;
    public final int e;
    public final zq6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public lh6(f23 f23Var, int i) {
        bk3 bk3Var = f23Var instanceof bk3 ? (bk3) f23Var : null;
        this.c = bk3Var == null ? ng3.a : bk3Var;
        this.d = f23Var;
        this.e = i;
        this.f = new zq6();
        this.h = new Object();
    }

    @Override // bk3
    public final uv3 a(long j, rwd rwdVar, c23 c23Var) {
        return this.c.a(j, rwdVar, c23Var);
    }

    @Override // bk3
    public final void b(long j, td1 td1Var) {
        this.c.b(j, td1Var);
    }

    @Override // f23
    public final void d(c23 c23Var, Runnable runnable) {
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
                    this.d.d(this, new sxf(this, i, false, (byte) 6));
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

    @Override // f23
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
