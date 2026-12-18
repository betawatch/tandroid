// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ lu0(xu0 xu0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = xu0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        xu0 xu0Var = this.b;
        switch (b) {
            case 0:
                xu0Var.l0.setLoading(false);
                xu0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                xu0Var.e0.setLoading(false);
                xu0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
