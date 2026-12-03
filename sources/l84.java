// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class l84 implements ac6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u84 b;

    public /* synthetic */ l84(u84 u84Var, byte b) {
        this.a = b;
        this.b = u84Var;
    }

    @Override // ac6
    public final void invoke(Object obj) {
        byte b = this.a;
        u84 u84Var = this.b;
        hl8 hl8Var = (hl8) obj;
        switch (b) {
            case 2:
                hl8Var.K(u84Var.P);
                break;
            default:
                hl8Var.C(u84Var.R);
                break;
        }
    }
}
