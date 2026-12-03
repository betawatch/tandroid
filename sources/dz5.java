// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class dz5 extends pz5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = qx.a;
        long j = pz5.a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile(this, j);
        ni2 ni2Var = mi2Var instanceof ni2 ? (ni2) mi2Var : null;
        if (ni2Var != null) {
            pz5 j2 = ni2Var.j();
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

    @Override // pz5
    public final boolean s() {
        return this.d;
    }

    @Override // pz5
    public final boolean t() {
        return true;
    }
}
