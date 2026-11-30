// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class s1a extends wr2 implements no7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(s1a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = ex.a.objectFieldOffset(s1a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public s1a(long j, s1a s1aVar, int i) {
        super(s1aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // wr2
    public final boolean d() {
        return ex.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, vx2 vx2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = ex.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            s1a s1aVar = this;
            if (unsafe.compareAndSwapInt(s1aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = s1aVar;
        }
    }
}
