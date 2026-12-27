// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm1 b;
    public final /* synthetic */ elb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ rl1(jm1 jm1Var, elb elbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jm1Var;
        this.c = elbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        elb elbVar = this.c;
        jm1 jm1Var = this.b;
        switch (b) {
            case 0:
                jm1Var.D0.setLoading(false);
                elbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                jm1Var.J0.setLoading(false);
                elbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                jm1Var.J0.setLoading(false);
                elbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
