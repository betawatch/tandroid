// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj1 implements def {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk1 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ oj1(gk1 gk1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = gk1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // def
    public final void f(t0c t0cVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        gk1 gk1Var = this.b;
        switch (b) {
            case 0:
                gk1Var.G(false, t0cVar, twoStepVerificationActivity);
                break;
            case 1:
                gk1Var.G(true, t0cVar, twoStepVerificationActivity);
                break;
            default:
                gk1Var.G(true, t0cVar, twoStepVerificationActivity);
                break;
        }
    }
}
