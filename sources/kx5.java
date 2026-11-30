// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class kx5 extends wx5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = ex.a;
        long j = wx5.a;
        gh2 gh2Var = (gh2) unsafe.getObjectVolatile(this, j);
        hh2 hh2Var = gh2Var instanceof hh2 ? (hh2) gh2Var : null;
        if (hh2Var != null) {
            wx5 j2 = hh2Var.j();
            while (!j2.s()) {
                gh2 gh2Var2 = (gh2) ex.a.getObjectVolatile(j2, j);
                hh2 hh2Var2 = gh2Var2 instanceof hh2 ? (hh2) gh2Var2 : null;
                if (hh2Var2 != null) {
                    j2 = hh2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // wx5
    public final boolean s() {
        return this.d;
    }

    @Override // wx5
    public final boolean t() {
        return true;
    }
}
