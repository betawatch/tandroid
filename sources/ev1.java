// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv1 b;

    public /* synthetic */ ev1(fv1 fv1Var, byte b) {
        this.a = b;
        this.b = fv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fv1 fv1Var = this.b;
        switch (b) {
            case 0:
                ju1 ju1Var = fv1Var.L.e0;
                if (ju1Var != null) {
                    ju1Var.X0 = false;
                    o12 o12Var = ju1Var.Y0;
                    if (o12Var != null) {
                        o12Var.s(false);
                        break;
                    }
                }
                break;
            default:
                ju1 ju1Var2 = fv1Var.L.e0;
                if (ju1Var2 != null) {
                    ju1Var2.u1();
                    break;
                }
                break;
        }
    }
}
