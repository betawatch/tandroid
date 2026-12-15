// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk1 b;
    public final /* synthetic */ tbb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ck1(vk1 vk1Var, tbb tbbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = vk1Var;
        this.c = tbbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        tbb tbbVar = this.c;
        vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                vk1Var.A0.setLoading(false);
                tbbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                vk1Var.G0.setLoading(false);
                tbbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                vk1Var.G0.setLoading(false);
                tbbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
