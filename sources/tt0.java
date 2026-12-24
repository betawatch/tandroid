// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ tt0(fu0 fu0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = fu0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        fu0 fu0Var = this.b;
        switch (b) {
            case 0:
                fu0Var.i0.setLoading(false);
                fu0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                fu0Var.b0.setLoading(false);
                fu0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
