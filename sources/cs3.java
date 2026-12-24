// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cs3 extends d5a {
    public static final /* synthetic */ long f = cy.a.objectFieldOffset(cs3.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // d5a, t26
    public final void f(Object obj) {
        g(obj);
    }

    @Override // d5a, t26
    public final void g(Object obj) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    k88.b(l4f.a(this.e), ade.a(obj));
                    return;
                } else {
                    cub.b("Already resumed");
                    return;
                }
            }
            cs3 cs3Var = this;
            if (unsafe.compareAndSwapInt(cs3Var, j, 0, 2)) {
                return;
            } else {
                this = cs3Var;
            }
        }
    }
}
