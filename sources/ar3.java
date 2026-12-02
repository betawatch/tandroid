// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
