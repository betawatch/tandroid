// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class g19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n19 b;

    public /* synthetic */ g19(n19 n19Var, byte b) {
        this.a = b;
        this.b = n19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n19 n19Var = this.b;
        switch (b) {
            case 0:
                k31.u(n19Var.getContext(), "https://" + cq7.w1(n19Var.S1).S2 + "/nft/" + n19Var.x2.slug);
                break;
            case 1:
                try {
                    n19Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                n19Var.i2.c(n19Var.E2);
                break;
            default:
                n19Var.I2[0].setVisibility(8);
                break;
        }
    }
}
