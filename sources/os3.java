// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class os3 extends n2a {
    public static final /* synthetic */ long f = ny.a.objectFieldOffset(os3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // n2a, v26
    public final void f(Object obj) {
        g(obj);
    }

    @Override // n2a, v26
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    l1g.a(dph.a(this.e), sch.a(obj));
                    return;
                } else {
                    vce.b("Already resumed");
                    return;
                }
            }
            os3 os3Var = this;
            if (unsafe.compareAndSwapInt(os3Var, j, 0, 2)) {
                return;
            } else {
                this = os3Var;
            }
        }
    }
}
