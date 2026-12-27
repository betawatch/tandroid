// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql1 implements nbe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm1 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ ql1(jm1 jm1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jm1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // nbe
    public final void e(d4c d4cVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        jm1 jm1Var = this.b;
        switch (b) {
            case 0:
                jm1Var.G(false, d4cVar, twoStepVerificationActivity);
                break;
            case 1:
                jm1Var.G(true, d4cVar, twoStepVerificationActivity);
                break;
            default:
                jm1Var.G(true, d4cVar, twoStepVerificationActivity);
                break;
        }
    }
}
