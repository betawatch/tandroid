// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class u16 extends g26 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u16() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = cy.a;
        long j = g26.a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        ij2 ij2Var = hj2Var instanceof ij2 ? (ij2) hj2Var : null;
        if (ij2Var != null) {
            g26 j2 = ij2Var.j();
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

    @Override // g26
    public final boolean s() {
        return this.d;
    }

    @Override // g26
    public final boolean t() {
        return true;
    }
}
