// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class iy5 extends uy5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = dx.a;
        long j = uy5.a;
        zh2 zh2Var = (zh2) unsafe.getObjectVolatile(this, j);
        ai2 ai2Var = zh2Var instanceof ai2 ? (ai2) zh2Var : null;
        if (ai2Var != null) {
            uy5 j2 = ai2Var.j();
            while (!j2.s()) {
                zh2 zh2Var2 = (zh2) dx.a.getObjectVolatile(j2, j);
                ai2 ai2Var2 = zh2Var2 instanceof ai2 ? (ai2) zh2Var2 : null;
                if (ai2Var2 != null) {
                    j2 = ai2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // uy5
    public final boolean s() {
        return this.d;
    }

    @Override // uy5
    public final boolean t() {
        return true;
    }
}
