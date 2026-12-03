// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ar3 extends tz9 {
    public static final /* synthetic */ long f = qx.a.objectFieldOffset(ar3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // tz9, pz5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // tz9, pz5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = qx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    rdc.c(rwe.a(this.e), m5e.a(obj));
                    return;
                } else {
                    knb.g("Already resumed");
                    return;
                }
            }
            ar3 ar3Var = this;
            if (unsafe.compareAndSwapInt(ar3Var, j, 0, 2)) {
                return;
            } else {
                this = ar3Var;
            }
        }
    }
}
