// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class p56 extends yx2 implements ee3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(p56.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = ex.a.objectFieldOffset(p56.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ ee3 c;
    public final yx2 d;
    public final int e;
    public final af6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public p56(yx2 yx2Var, int i) {
        ee3 ee3Var = yx2Var instanceof ee3 ? (ee3) yx2Var : null;
        this.c = ee3Var == null ? kb3.a : ee3Var;
        this.d = yx2Var;
        this.e = i;
        this.f = new af6();
        this.h = new Object();
    }

    @Override // ee3
    public final op3 a(long j, dvb dvbVar, vx2 vx2Var) {
        return this.c.a(j, dvbVar, vx2Var);
    }

    @Override // ee3
    public final void b(long j, xa1 xa1Var) {
        this.c.b(j, xa1Var);
    }

    @Override // yx2
    public final void c(vx2 vx2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = ex.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new ftd((Object) this, (Object) f, false, (byte) 6));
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

    @Override // yx2
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
