// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sr6 implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bv6 b;

    public /* synthetic */ sr6(bv6 bv6Var, byte b) {
        this.a = b;
        this.b = bv6Var;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        bv6 bv6Var = this.b;
        switch (b) {
            case 0:
                bv6Var.b[bv6Var.a].d();
                bv6Var.O1(true, true);
                break;
            default:
                bv6Var.r0 = true;
                if (bv6Var.a != 0) {
                    bv6Var.a2(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
