// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hb6 extends kz2 implements gh3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(hb6.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = ny.a.objectFieldOffset(hb6.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ gh3 c;
    public final kz2 d;
    public final int e;
    public final sk6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public hb6(kz2 kz2Var, int i) {
        gh3 gh3Var = kz2Var instanceof gh3 ? (gh3) kz2Var : null;
        this.c = gh3Var == null ? qd3.a : gh3Var;
        this.d = kz2Var;
        this.e = i;
        this.f = new sk6();
        this.h = new Object();
    }

    @Override // gh3
    public final ts3 a(long j, tne tneVar, hz2 hz2Var) {
        return this.c.a(j, tneVar, hz2Var);
    }

    @Override // gh3
    public final void b(long j, lc1 lc1Var) {
        this.c.b(j, lc1Var);
    }

    @Override // kz2
    public final void d(hz2 hz2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = ny.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable i = i();
                if (i != null) {
                    this.d.d(this, new zng(this, i, false, (byte) 6));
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

    @Override // kz2
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
