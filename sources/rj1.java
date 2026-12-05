// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;
    public final /* synthetic */ c9b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ rj1(jk1 jk1Var, c9b c9bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = c9bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        c9b c9bVar = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                jk1Var.A0.setLoading(false);
                c9bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                jk1Var.G0.setLoading(false);
                c9bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                jk1Var.G0.setLoading(false);
                c9bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
