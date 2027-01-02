// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj1 b;
    public final /* synthetic */ tza c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ij1(zj1 zj1Var, tza tzaVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = zj1Var;
        this.c = tzaVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        tza tzaVar = this.c;
        zj1 zj1Var = this.b;
        switch (b) {
            case 0:
                zj1Var.D0.setLoading(false);
                tzaVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                zj1Var.J0.setLoading(false);
                tzaVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                zj1Var.J0.setLoading(false);
                tzaVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
