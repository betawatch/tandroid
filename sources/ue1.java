// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ue1(ve1 ve1Var, boolean z, byte b) {
        this.a = b;
        this.b = ve1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ve1 ve1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ve1Var.Y0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    ve1Var.c1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
