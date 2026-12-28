// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk1 implements g2f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk1 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ fk1(yk1 yk1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = yk1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // g2f
    public final void f(y2c y2cVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                yk1Var.G(false, y2cVar, twoStepVerificationActivity);
                break;
            case 1:
                yk1Var.G(true, y2cVar, twoStepVerificationActivity);
                break;
            default:
                yk1Var.G(true, y2cVar, twoStepVerificationActivity);
                break;
        }
    }
}
