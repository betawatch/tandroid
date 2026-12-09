// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class e7a extends st2 implements mu7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(e7a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(e7a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public e7a(long j, e7a e7aVar, int i) {
        super(e7aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // st2
    public final boolean d() {
        return cy.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, tz2 tz2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            e7a e7aVar = this;
            if (unsafe.compareAndSwapInt(e7aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = e7aVar;
        }
    }
}
