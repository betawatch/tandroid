// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ nt0(zt0 zt0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = zt0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        zt0 zt0Var = this.b;
        switch (b) {
            case 0:
                zt0Var.i0.setLoading(false);
                zt0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                zt0Var.b0.setLoading(false);
                zt0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
