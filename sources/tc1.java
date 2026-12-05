// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ tc1(uc1 uc1Var, boolean z, byte b) {
        this.a = b;
        this.b = uc1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uc1 uc1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    uc1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    uc1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
