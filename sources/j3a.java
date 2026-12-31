// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class j3a extends as2 implements es7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(j3a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = jy.a.objectFieldOffset(j3a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public j3a(long j, j3a j3aVar, int i) {
        super(j3aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // as2
    public final boolean d() {
        return jy.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, ux2 ux2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = jy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            j3a j3aVar = this;
            if (unsafe.compareAndSwapInt(j3aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = j3aVar;
        }
    }
}
