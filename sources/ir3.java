// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ir3 extends x1a {
    public static final /* synthetic */ long f = ay.a.objectFieldOffset(ir3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // x1a, h16
    public final void f(Object obj) {
        g(obj);
    }

    @Override // x1a, h16
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ay.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    vfc.c(zye.a(this.e), s7e.a(obj));
                    return;
                } else {
                    xpb.d("Already resumed");
                    return;
                }
            }
            ir3 ir3Var = this;
            if (unsafe.compareAndSwapInt(ir3Var, j, 0, 2)) {
                return;
            } else {
                this = ir3Var;
            }
        }
    }
}
