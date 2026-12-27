// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pv3 extends fca {
    public static final /* synthetic */ long f = cz.a.objectFieldOffset(pv3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // fca, n86
    public final void f(Object obj) {
        g(obj);
    }

    @Override // fca, n86
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    ace.c(uxg.a(this.e), hlg.a(obj));
                    return;
                } else {
                    dld.b("Already resumed");
                    return;
                }
            }
            pv3 pv3Var = this;
            if (unsafe.compareAndSwapInt(pv3Var, j, 0, 2)) {
                return;
            } else {
                this = pv3Var;
            }
        }
    }
}
