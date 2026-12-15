// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk1 b;
    public final /* synthetic */ pbb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ck1(vk1 vk1Var, pbb pbbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = vk1Var;
        this.c = pbbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        pbb pbbVar = this.c;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                vk1Var.A0.setLoading(false);
                pbbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                vk1Var.G0.setLoading(false);
                pbbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                vk1Var.G0.setLoading(false);
                pbbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
