// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class a2a extends ts2 implements xo7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(a2a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = fy.a.objectFieldOffset(a2a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public a2a(long j, a2a a2aVar, int i) {
        super(a2aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // ts2
    public final boolean d() {
        return fy.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, sy2 sy2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = fy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            a2a a2aVar = this;
            if (unsafe.compareAndSwapInt(a2aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = a2aVar;
        }
    }
}
