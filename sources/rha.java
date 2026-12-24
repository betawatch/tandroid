// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class rha extends mw2 implements q28 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(rha.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = ez.a.objectFieldOffset(rha.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public rha(long j, rha rhaVar, int i) {
        super(rhaVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // mw2
    public final boolean d() {
        return ez.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, k23 k23Var);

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
            rha rhaVar = this;
            if (unsafe.compareAndSwapInt(rhaVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = rhaVar;
        }
    }
}
