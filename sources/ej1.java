// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj1 b;
    public final /* synthetic */ v6b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ej1(wj1 wj1Var, v6b v6bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = wj1Var;
        this.c = v6bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        v6b v6bVar = this.c;
        wj1 wj1Var = this.b;
        switch (b) {
            case 0:
                wj1Var.A0.setLoading(false);
                v6bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                wj1Var.G0.setLoading(false);
                v6bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                wj1Var.G0.setLoading(false);
                v6bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
