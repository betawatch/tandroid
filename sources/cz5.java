// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class cz5 extends oz5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = qx.a;
        long j = oz5.a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile(this, j);
        ni2 ni2Var = mi2Var instanceof ni2 ? (ni2) mi2Var : null;
        if (ni2Var != null) {
            oz5 j2 = ni2Var.j();
            while (!j2.s()) {
                mi2 mi2Var2 = (mi2) qx.a.getObjectVolatile(j2, j);
                ni2 ni2Var2 = mi2Var2 instanceof ni2 ? (ni2) mi2Var2 : null;
                if (ni2Var2 != null) {
                    j2 = ni2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // oz5
    public final boolean s() {
        return this.d;
    }

    @Override // oz5
    public final boolean t() {
        return true;
    }
}
