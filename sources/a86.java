// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a86 extends xx2 implements qf3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(a86.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = jy.a.objectFieldOffset(a86.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ qf3 c;
    public final xx2 d;
    public final int e;
    public final wh6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public a86(xx2 xx2Var, int i) {
        qf3 qf3Var = xx2Var instanceof qf3 ? (qf3) xx2Var : null;
        this.c = qf3Var == null ? cc3.a : qf3Var;
        this.d = xx2Var;
        this.e = i;
        this.f = new wh6();
        this.h = new Object();
    }

    @Override // qf3
    public final er3 a(long j, rze rzeVar, ux2 ux2Var) {
        return this.c.a(j, rzeVar, ux2Var);
    }

    @Override // qf3
    public final void b(long j, xb1 xb1Var) {
        this.c.b(j, xb1Var);
    }

    @Override // xx2
    public final void d(ux2 ux2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = jy.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable i = i();
                if (i != null) {
                    this.d.d(this, new hzg(this, i, false, (byte) 6));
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

    @Override // xx2
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
