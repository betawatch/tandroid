// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ou3 extends zaa {
    public static final /* synthetic */ long f = ey.a.objectFieldOffset(ou3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // zaa, n76
    public final void f(Object obj) {
        g(obj);
    }

    @Override // zaa, n76
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = ey.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    hd8.b(wbf.a(this.e), hze.a(obj));
                    return;
                } else {
                    wzb.b("Already resumed");
                    return;
                }
            }
            ou3 ou3Var = this;
            if (unsafe.compareAndSwapInt(ou3Var, j, 0, 2)) {
                return;
            } else {
                this = ou3Var;
            }
        }
    }
}
