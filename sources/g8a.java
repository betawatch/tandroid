// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class g8a extends du2 implements av7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(g8a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(g8a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public g8a(long j, g8a g8aVar, int i) {
        super(g8aVar);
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
            g8a g8aVar = this;
            if (unsafe.compareAndSwapInt(g8aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = g8aVar;
        }
    }
}
