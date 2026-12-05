// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k15 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ i15(k15 k15Var, boolean z, byte b) {
        this.a = b;
        this.b = k15Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        k15 k15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    k15Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    k15Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
