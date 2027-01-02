// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class st0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ st0(du0 du0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = du0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        du0 du0Var = this.b;
        switch (b) {
            case 0:
                du0Var.l0.setLoading(false);
                du0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                du0Var.e0.setLoading(false);
                du0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
