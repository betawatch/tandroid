// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y41 b;

    public /* synthetic */ i41(y41 y41Var, byte b) {
        this.a = b;
        this.b = y41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y41 y41Var = this.b;
        switch (b) {
            case 0:
                y41Var.onExitTransitionStart();
                break;
            case 1:
                y41Var.onEnterTransitionStart();
                break;
            default:
                try {
                    y41Var.performHapticFeedback(3, 2);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
