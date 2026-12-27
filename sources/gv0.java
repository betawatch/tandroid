// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ gv0(rv0 rv0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = rv0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        rv0 rv0Var = this.b;
        switch (b) {
            case 0:
                rv0Var.l0.setLoading(false);
                rv0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                rv0Var.e0.setLoading(false);
                rv0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
