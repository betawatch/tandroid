// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class og8 implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sg8 b;

    public /* synthetic */ og8(sg8 sg8Var, byte b) {
        this.a = b;
        this.b = sg8Var;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        sg8 sg8Var = this.b;
        switch (b) {
            case 0:
                sg8Var.c(true);
                sg8Var.U.V1(null, 0, true);
                break;
            default:
                sg8Var.c(true);
                sg8Var.U.finishFragment();
                break;
        }
    }
}
