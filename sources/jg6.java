// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jg6 extends l13 implements fj3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(jg6.class, "runningWorkers$volatile");
    public static final /* synthetic */ long r = ey.a.objectFieldOffset(jg6.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ fj3 c;
    public final l13 d;
    public final int e;
    public final xp6 f;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public jg6(l13 l13Var, int i) {
        fj3 fj3Var = l13Var instanceof fj3 ? (fj3) l13Var : null;
        this.c = fj3Var == null ? rf3.a : fj3Var;
        this.d = l13Var;
        this.e = i;
        this.f = new xp6();
        this.h = new Object();
    }

    @Override // fj3
    public final tu3 a(long j, ibc ibcVar, i13 i13Var) {
        return this.c.a(j, ibcVar, i13Var);
    }

    @Override // fj3
    public final void b(long j, ad1 ad1Var) {
        this.c.b(j, ad1Var);
    }

    @Override // l13
    public final void c(i13 i13Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = ey.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable h = h();
                if (h != null) {
                    this.d.c(this, new vbe(this, h, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable h() {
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

    @Override // l13
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
