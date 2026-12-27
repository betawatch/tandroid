// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr6 implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu6 b;

    public /* synthetic */ mr6(vu6 vu6Var, byte b) {
        this.a = b;
        this.b = vu6Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        vu6 vu6Var = this.b;
        switch (b) {
            case 0:
                vu6Var.b[vu6Var.a].d();
                vu6Var.O1(true, true);
                break;
            default:
                vu6Var.r0 = true;
                if (vu6Var.a != 0) {
                    vu6Var.a2(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
