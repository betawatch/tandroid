// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class k9a extends qt2 implements mw7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(k9a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = ny.a.objectFieldOffset(k9a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public k9a(long j, k9a k9aVar, int i) {
        super(k9aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // qt2
    public final boolean d() {
        return ny.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, jz2 jz2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            k9a k9aVar = this;
            if (unsafe.compareAndSwapInt(k9aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = k9aVar;
        }
    }
}
