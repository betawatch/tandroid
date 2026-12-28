// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class j26 extends v26 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j26() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = ny.a;
        long j = v26.a;
        ri2 ri2Var = (ri2) unsafe.getObjectVolatile(this, j);
        si2 si2Var = ri2Var instanceof si2 ? (si2) ri2Var : null;
        if (si2Var != null) {
            v26 j2 = si2Var.j();
            while (!j2.s()) {
                ri2 ri2Var2 = (ri2) ny.a.getObjectVolatile(j2, j);
                si2 si2Var2 = ri2Var2 instanceof si2 ? (si2) ri2Var2 : null;
                if (si2Var2 != null) {
                    j2 = si2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // v26
    public final boolean s() {
        return this.d;
    }

    @Override // v26
    public final boolean t() {
        return true;
    }
}
