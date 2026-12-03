// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;
    public final /* synthetic */ p7b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ rj1(jk1 jk1Var, p7b p7bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = p7bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        p7b p7bVar = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                jk1Var.A0.setLoading(false);
                p7bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                jk1Var.G0.setLoading(false);
                p7bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                jk1Var.G0.setLoading(false);
                p7bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
