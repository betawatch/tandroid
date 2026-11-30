// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fz7 implements dt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h08 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ fz7(h08 h08Var, boolean z, byte b) {
        this.a = b;
        this.b = h08Var;
        this.c = z;
    }

    @Override // dt3
    public final void a(pta ptaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        h08 h08Var = this.b;
        switch (b) {
            case 0:
                rz7 rz7Var = h08Var.m1;
                if (ptaVar == h08Var.s1) {
                    h08Var.s1 = null;
                    if (!z2) {
                        rz7Var.setVisibility(8);
                        fa8.e(h08Var.v1).g();
                        rz7Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                bz7 bz7Var = h08Var.c1;
                if (ptaVar == h08Var.l1) {
                    h08Var.l1 = null;
                    if (!z2) {
                        bz7Var.setVisibility(8);
                    }
                    bz7Var.setMaskProvider(null);
                    break;
                }
                break;
        }
    }
}
