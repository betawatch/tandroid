// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj1 implements cef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj1 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ hj1(zj1 zj1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = zj1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // cef
    public final void e(yyb yybVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        zj1 zj1Var = this.b;
        switch (b) {
            case 0:
                zj1Var.G(false, yybVar, twoStepVerificationActivity);
                break;
            case 1:
                zj1Var.G(true, yybVar, twoStepVerificationActivity);
                break;
            default:
                zj1Var.G(true, yybVar, twoStepVerificationActivity);
                break;
        }
    }
}
