// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
