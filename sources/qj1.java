// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj1 implements bdc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ qj1(jk1 jk1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // bdc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                jk1Var.G(false, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                break;
            case 1:
                jk1Var.G(true, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                break;
            default:
                jk1Var.G(true, tL_inputCheckPasswordSRP, twoStepVerificationActivity);
                break;
        }
    }
}
