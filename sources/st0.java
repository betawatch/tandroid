// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class st0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ st0(eu0 eu0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = eu0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        eu0 eu0Var = this.b;
        switch (b) {
            case 0:
                eu0Var.i0.setLoading(false);
                eu0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                eu0Var.b0.setLoading(false);
                eu0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
