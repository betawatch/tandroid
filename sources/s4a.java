// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class s4a extends it2 implements nr7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(s4a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = qx.a.objectFieldOffset(s4a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public s4a(long j, s4a s4aVar, int i) {
        super(s4aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // it2
    public final boolean d() {
        return qx.a.getIntVolatile(this, f) == g() && c() != null;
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
            Unsafe unsafe = qx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            s4a s4aVar = this;
            if (unsafe.compareAndSwapInt(s4aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = s4aVar;
        }
    }
}
