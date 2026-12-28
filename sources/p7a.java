// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class p7a extends pt2 implements gv7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(p7a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = ny.a.objectFieldOffset(p7a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public p7a(long j, p7a p7aVar, int i) {
        super(p7aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // pt2
    public final boolean d() {
        return ny.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, hz2 hz2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            p7a p7aVar = this;
            if (unsafe.compareAndSwapInt(p7aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = p7aVar;
        }
    }
}
