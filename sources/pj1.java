// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk1 b;
    public final /* synthetic */ t4b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ pj1(gk1 gk1Var, t4b t4bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = gk1Var;
        this.c = t4bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        t4b t4bVar = this.c;
        gk1 gk1Var = this.b;
        switch (b) {
            case 0:
                gk1Var.D0.setLoading(false);
                t4bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                gk1Var.J0.setLoading(false);
                t4bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                gk1Var.J0.setLoading(false);
                t4bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
