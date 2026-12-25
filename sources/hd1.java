// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd1 implements kz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd1 b;

    public /* synthetic */ hd1(nd1 nd1Var, byte b) {
        this.a = b;
        this.b = nd1Var;
    }

    @Override // kz3
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        nd1 nd1Var = this.b;
        switch (b) {
            case 0:
                nd1Var.g0 = nd1Var.S ? f / 500.0f : 1.0f - (f / 500.0f);
                nd1Var.fragmentView.invalidate();
                break;
            default:
                nd1Var.J = f / 500.0f;
                nd1Var.fragmentView.invalidate();
                break;
        }
    }
}
