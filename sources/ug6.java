// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug6 implements fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak6 b;

    public /* synthetic */ ug6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                ak6Var.b[ak6Var.a].d();
                ak6Var.x1(true, true);
                break;
            default:
                ak6Var.m0 = true;
                if (ak6Var.a != 0) {
                    ak6Var.I1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
