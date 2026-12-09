// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jr3 extends g2a {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(jr3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // g2a, j16
    public final void f(Object obj) {
        g(obj);
    }

    @Override // g2a, j16
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    hgc.c(ize.a(this.e), z7e.a(obj));
                    return;
                } else {
                    bqb.d("Already resumed");
                    return;
                }
            }
            jr3 jr3Var = this;
            if (unsafe.compareAndSwapInt(jr3Var, j, 0, 2)) {
                return;
            } else {
                this = jr3Var;
            }
        }
    }
}
