// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ pt0(au0 au0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = au0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        au0 au0Var = this.b;
        switch (b) {
            case 0:
                au0Var.i0.setLoading(false);
                au0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                au0Var.b0.setLoading(false);
                au0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
