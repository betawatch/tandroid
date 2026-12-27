// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class kga extends dw2 implements x18 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(kga.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = cz.a.objectFieldOffset(kga.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public kga(long j, kga kgaVar, int i) {
        super(kgaVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // dw2
    public final boolean d() {
        return cz.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, b23 b23Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            kga kgaVar = this;
            if (unsafe.compareAndSwapInt(kgaVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = kgaVar;
        }
    }
}
