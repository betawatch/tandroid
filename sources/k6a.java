// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class k6a extends nt2 implements ht7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(k6a.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long f = wx.a.objectFieldOffset(k6a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long d;

    public k6a(long j, k6a k6aVar, int i) {
        super(k6aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // nt2
    public final boolean d() {
        return wx.a.getIntVolatile(this, f) == g() && c() != null;
    }

    public final boolean f() {
        return e.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, oz2 oz2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = wx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            k6a k6aVar = this;
            if (unsafe.compareAndSwapInt(k6aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = k6aVar;
        }
    }
}
