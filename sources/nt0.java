// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ nt0(zt0 zt0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = zt0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        zt0 zt0Var = this.b;
        switch (b) {
            case 0:
                zt0Var.i0.setLoading(false);
                zt0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                zt0Var.b0.setLoading(false);
                zt0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
