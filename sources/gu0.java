// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ gu0(ru0 ru0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = ru0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        ru0 ru0Var = this.b;
        switch (b) {
            case 0:
                ru0Var.l0.setLoading(false);
                ru0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                ru0Var.e0.setLoading(false);
                ru0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
