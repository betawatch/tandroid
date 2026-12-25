// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ kv0(vv0 vv0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = vv0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        vv0 vv0Var = this.b;
        switch (b) {
            case 0:
                vv0Var.l0.setLoading(false);
                vv0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                vv0Var.e0.setLoading(false);
                vv0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
