// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class jha extends ew2 implements l28 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(jha.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = cz.a.objectFieldOffset(jha.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public jha(long j, jha jhaVar, int i) {
        super(jhaVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // ew2
    public final boolean d() {
        return cz.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, c23 c23Var);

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
            jha jhaVar = this;
            if (unsafe.compareAndSwapInt(jhaVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = jhaVar;
        }
    }
}
