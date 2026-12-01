// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ at0(mt0 mt0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = mt0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        mt0 mt0Var = this.b;
        switch (b) {
            case 0:
                mt0Var.i0.setLoading(false);
                mt0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                mt0Var.b0.setLoading(false);
                mt0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
