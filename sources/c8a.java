// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class c8a extends du2 implements wu7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(c8a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(c8a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public c8a(long j, c8a c8aVar, int i) {
        super(c8aVar);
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
            c8a c8aVar = this;
            if (unsafe.compareAndSwapInt(c8aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = c8aVar;
        }
    }
}
