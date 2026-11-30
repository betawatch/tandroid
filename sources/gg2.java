// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg2 implements tl6, tqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg2 b;

    public /* synthetic */ gg2(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override // tl6
    public final boolean a(ul6 ul6Var, boolean z) {
        lg2 lg2Var = this.b.d;
        return lg2Var.h0(lg2Var.a.E(((Integer) ul6Var.getTag()).intValue()), !z, ul6Var);
    }

    @Override // tqa
    public final void l(int i) {
        byte b = this.a;
        boolean z = true;
        hg2 hg2Var = this.b;
        switch (b) {
            case 1:
                lg2 lg2Var = hg2Var.d;
                if (lg2Var.r != null) {
                    int i2 = lg2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    lg2Var.p1 = i;
                    if (z) {
                        fg2 z0 = lg2Var.z0();
                        lg2Var.E0();
                        lg2Var.C0(z0);
                    }
                    lg2Var.a.g(lg2Var.P0);
                    break;
                }
                break;
            default:
                hg2Var.d.s1 = i + 1;
                break;
        }
    }

    @Override // tqa
    public final void o() {
        byte b = this.a;
    }

    private final void b() {
    }

    private final void c() {
    }
}
