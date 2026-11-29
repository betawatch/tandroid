// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class cx5 extends ox5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = fy.a;
        long j = ox5.a;
        ei2 ei2Var = (ei2) unsafe.getObjectVolatile(this, j);
        fi2 fi2Var = ei2Var instanceof fi2 ? (fi2) ei2Var : null;
        if (fi2Var != null) {
            ox5 j2 = fi2Var.j();
            while (!j2.s()) {
                ei2 ei2Var2 = (ei2) fy.a.getObjectVolatile(j2, j);
                fi2 fi2Var2 = ei2Var2 instanceof fi2 ? (fi2) ei2Var2 : null;
                if (fi2Var2 != null) {
                    j2 = fi2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // ox5
    public final boolean s() {
        return this.d;
    }

    @Override // ox5
    public final boolean t() {
        return true;
    }
}
