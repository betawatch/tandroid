// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk1 b;
    public final /* synthetic */ vbb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ck1(vk1 vk1Var, vbb vbbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = vk1Var;
        this.c = vbbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        vbb vbbVar = this.c;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                vk1Var.A0.setLoading(false);
                vbbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                vk1Var.G0.setLoading(false);
                vbbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                vk1Var.G0.setLoading(false);
                vbbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
