// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class r16 extends d26 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r16() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = cy.a;
        long j = d26.a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        ij2 ij2Var = hj2Var instanceof ij2 ? (ij2) hj2Var : null;
        if (ij2Var != null) {
            d26 j2 = ij2Var.j();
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

    @Override // d26
    public final boolean s() {
        return this.d;
    }

    @Override // d26
    public final boolean t() {
        return true;
    }
}
