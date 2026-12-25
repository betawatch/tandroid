// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tv3 extends nba {
    public static final /* synthetic */ long f = ez.a.objectFieldOffset(tv3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // nba, s86
    public final void f(Object obj) {
        g(obj);
    }

    @Override // nba, s86
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ez.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    nrc.c(fdf.a(this.e), s0f.a(obj));
                    return;
                } else {
                    qac.g("Already resumed");
                    return;
                }
            }
            tv3 tv3Var = this;
            if (unsafe.compareAndSwapInt(tv3Var, j, 0, 2)) {
                return;
            } else {
                this = tv3Var;
            }
        }
    }
}
