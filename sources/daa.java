// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class daa extends bu2 implements fw7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(daa.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(daa.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public daa(long j, daa daaVar, int i) {
        super(daaVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // bu2
    public final boolean d() {
        return cy.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, a03 a03Var);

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
            daa daaVar = this;
            if (unsafe.compareAndSwapInt(daaVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = daaVar;
        }
    }
}
