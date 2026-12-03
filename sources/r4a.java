// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class r4a extends it2 implements mr7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(r4a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = qx.a.objectFieldOffset(r4a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public r4a(long j, r4a r4aVar, int i) {
        super(r4aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // it2
    public final boolean d() {
        return qx.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, jz2 jz2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = qx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            r4a r4aVar = this;
            if (unsafe.compareAndSwapInt(r4aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = r4aVar;
        }
    }
}
