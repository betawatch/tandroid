// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fq3 extends dz9 {
    public static final /* synthetic */ long f = dx.a.objectFieldOffset(fq3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // dz9, uy5
    public final void f(Object obj) {
        g(obj);
    }

    @Override // dz9, uy5
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    wcc.c(tve.a(this.e), n4e.a(obj));
                    return;
                } else {
                    rmb.g("Already resumed");
                    return;
                }
            }
            fq3 fq3Var = this;
            if (unsafe.compareAndSwapInt(fq3Var, j, 0, 2)) {
                return;
            } else {
                this = fq3Var;
            }
        }
    }
}
