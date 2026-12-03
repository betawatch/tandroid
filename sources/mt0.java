// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ mt0(yt0 yt0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = yt0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        yt0 yt0Var = this.b;
        switch (b) {
            case 0:
                yt0Var.i0.setLoading(false);
                yt0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                yt0Var.b0.setLoading(false);
                yt0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
