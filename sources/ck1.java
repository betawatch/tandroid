// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk1 b;
    public final /* synthetic */ hab c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ck1(vk1 vk1Var, hab habVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = vk1Var;
        this.c = habVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        hab habVar = this.c;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                vk1Var.A0.setLoading(false);
                habVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                vk1Var.G0.setLoading(false);
                habVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                vk1Var.G0.setLoading(false);
                habVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
