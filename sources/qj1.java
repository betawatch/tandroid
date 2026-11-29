// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;
    public final /* synthetic */ q4b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ qj1(jk1 jk1Var, q4b q4bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = q4bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        q4b q4bVar = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                jk1Var.A0.setLoading(false);
                q4bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                jk1Var.G0.setLoading(false);
                q4bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                jk1Var.G0.setLoading(false);
                q4bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
