// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk1 b;
    public final /* synthetic */ z9b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ gk1(yk1 yk1Var, z9b z9bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = yk1Var;
        this.c = z9bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        z9b z9bVar = this.c;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                yk1Var.D0.setLoading(false);
                z9bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                yk1Var.J0.setLoading(false);
                z9bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                yk1Var.J0.setLoading(false);
                z9bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
