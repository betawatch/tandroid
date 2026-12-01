// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh6 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk6 b;

    public /* synthetic */ sh6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                yk6Var.b[yk6Var.a].e();
                yk6Var.x1(true, true);
                break;
            default:
                yk6Var.m0 = true;
                if (yk6Var.a != 0) {
                    yk6Var.I1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
