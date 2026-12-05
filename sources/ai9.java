// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci9 b;

    public /* synthetic */ ai9(ci9 ci9Var, byte b) {
        this.a = b;
        this.b = ci9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ci9 ci9Var = this.b;
        switch (b) {
            case 0:
                int i = ci9Var.a;
                di9 di9Var = ci9Var.w;
                if (i != 0) {
                    di9Var.onBackPressed();
                    break;
                } else {
                    di9Var.dismiss();
                    break;
                }
            default:
                pl.G3(ci9Var.n.d);
                break;
        }
    }
}
