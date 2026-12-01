// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj1 b;
    public final /* synthetic */ w6b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ej1(wj1 wj1Var, w6b w6bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = wj1Var;
        this.c = w6bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        w6b w6bVar = this.c;
        wj1 wj1Var = this.b;
        switch (b) {
            case 0:
                wj1Var.A0.setLoading(false);
                w6bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                wj1Var.G0.setLoading(false);
                w6bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                wj1Var.G0.setLoading(false);
                w6bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
