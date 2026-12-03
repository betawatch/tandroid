// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ar3 extends sz9 {
    public static final /* synthetic */ long f = qx.a.objectFieldOffset(ar3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // sz9, oz5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // sz9, oz5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = qx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    qdc.c(qwe.a(this.e), l5e.a(obj));
                    return;
                } else {
                    jnb.g("Already resumed");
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
