// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky8 b;

    public /* synthetic */ cy8(ky8 ky8Var, boolean z) {
        this.a = (byte) 0;
        this.b = ky8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ky8 ky8Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new cy8(ky8Var, (byte) 3));
                dg2 dg2Var = ky8Var.P;
                if (dg2Var != null) {
                    dg2Var.setVisibility(0);
                    dg2 dg2Var2 = ky8Var.P;
                    dg2Var2.j6 = null;
                    dg2Var2.invalidate();
                }
                ow1 ow1Var = ky8Var.i0;
                if (ow1Var != null) {
                    cn.g3(ow1Var);
                    ky8Var.i0 = null;
                    break;
                }
                break;
            case 1:
                ky8Var.b(false);
                break;
            case 2:
                ky8Var.b(false);
                break;
            default:
                ky8Var.c();
                break;
        }
    }

    public /* synthetic */ cy8(ky8 ky8Var, byte b) {
        this.a = b;
        this.b = ky8Var;
    }
}
