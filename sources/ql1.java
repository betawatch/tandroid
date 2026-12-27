// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im1 b;
    public final /* synthetic */ fkb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ ql1(im1 im1Var, fkb fkbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = im1Var;
        this.c = fkbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        fkb fkbVar = this.c;
        im1 im1Var = this.b;
        switch (b) {
            case 0:
                im1Var.D0.setLoading(false);
                fkbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                im1Var.J0.setLoading(false);
                fkbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                im1Var.J0.setLoading(false);
                fkbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
