// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;
    public final /* synthetic */ o7b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ rj1(jk1 jk1Var, o7b o7bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = o7bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        o7b o7bVar = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                jk1Var.A0.setLoading(false);
                o7bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                jk1Var.G0.setLoading(false);
                o7bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                jk1Var.G0.setLoading(false);
                o7bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
