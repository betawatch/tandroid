// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gq3 extends cz9 {
    public static final /* synthetic */ long f = dx.a.objectFieldOffset(gq3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // cz9, vy5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // cz9, vy5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    ucc.c(sve.a(this.e), m4e.a(obj));
                    return;
                } else {
                    qmb.g("Already resumed");
                    return;
                }
            }
            gq3 gq3Var = this;
            if (unsafe.compareAndSwapInt(gq3Var, j, 0, 2)) {
                return;
            } else {
                this = gq3Var;
            }
        }
    }
}
