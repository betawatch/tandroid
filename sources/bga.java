// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class bga extends jv2 implements c18 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(bga.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = ey.a.objectFieldOffset(bga.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public bga(long j, bga bgaVar, int i) {
        super(bgaVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // jv2
    public final boolean d() {
        return ey.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, i13 i13Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = ey.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            bga bgaVar = this;
            if (unsafe.compareAndSwapInt(bgaVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = bgaVar;
        }
    }
}
