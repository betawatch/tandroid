// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rga extends kw2 implements d28 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(rga.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = ez.a.objectFieldOffset(rga.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public rga(long j, rga rgaVar, int i) {
        super(rgaVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // kw2
    public final boolean d() {
        return ez.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, i23 i23Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            rga rgaVar = this;
            if (unsafe.compareAndSwapInt(rgaVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = rgaVar;
        }
    }
}
