// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class t16 extends f26 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t16() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = cy.a;
        long j = f26.a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        ij2 ij2Var = hj2Var instanceof ij2 ? (ij2) hj2Var : null;
        if (ij2Var != null) {
            f26 j2 = ij2Var.j();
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

    @Override // f26
    public final boolean s() {
        return this.d;
    }

    @Override // f26
    public final boolean t() {
        return true;
    }
}
