// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class od4 implements fl6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd4 b;

    public /* synthetic */ od4(yd4 yd4Var, byte b) {
        this.a = b;
        this.b = yd4Var;
    }

    @Override // fl6
    public final void invoke(Object obj) {
        byte b = this.a;
        yd4 yd4Var = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 2:
                cw8Var.L(yd4Var.P);
                break;
            default:
                cw8Var.D(yd4Var.R);
                break;
        }
    }
}
