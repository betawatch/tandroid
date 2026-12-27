// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl1 implements bae {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im1 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ pl1(im1 im1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = im1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // bae
    public final void e(w2c w2cVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        im1 im1Var = this.b;
        switch (b) {
            case 0:
                im1Var.G(false, w2cVar, twoStepVerificationActivity);
                break;
            case 1:
                im1Var.G(true, w2cVar, twoStepVerificationActivity);
                break;
            default:
                im1Var.G(true, w2cVar, twoStepVerificationActivity);
                break;
        }
    }
}
