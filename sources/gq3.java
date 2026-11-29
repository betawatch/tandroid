// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gq3 extends cx9 {
    public static final /* synthetic */ long f = fy.a.objectFieldOffset(gq3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // cx9, ox5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // cx9, ox5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = fy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    tac.c(hte.a(this.e), r1e.a(obj));
                    return;
                } else {
                    okb.g("Already resumed");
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
