// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk1 b;
    public final /* synthetic */ sbb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ck1(vk1 vk1Var, sbb sbbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = vk1Var;
        this.c = sbbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        sbb sbbVar = this.c;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                vk1Var.A0.setLoading(false);
                sbbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                vk1Var.G0.setLoading(false);
                sbbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                vk1Var.G0.setLoading(false);
                sbbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
