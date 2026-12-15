// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class i8a extends du2 implements cv7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(i8a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(i8a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public i8a(long j, i8a i8aVar, int i) {
        super(i8aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // du2
    public final boolean d() {
        return cy.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, d03 d03Var);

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
            i8a i8aVar = this;
            if (unsafe.compareAndSwapInt(i8aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = i8aVar;
        }
    }
}
