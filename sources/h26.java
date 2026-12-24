// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class h26 extends t26 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h26() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = cy.a;
        long j = t26.a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        ij2 ij2Var = hj2Var instanceof ij2 ? (ij2) hj2Var : null;
        if (ij2Var != null) {
            t26 j2 = ij2Var.j();
            while (!j2.s()) {
                hj2 hj2Var2 = (hj2) cy.a.getObjectVolatile(j2, j);
                ij2 ij2Var2 = hj2Var2 instanceof ij2 ? (ij2) hj2Var2 : null;
                if (ij2Var2 != null) {
                    j2 = ij2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // t26
    public final boolean s() {
        return this.d;
    }

    @Override // t26
    public final boolean t() {
        return true;
    }
}
