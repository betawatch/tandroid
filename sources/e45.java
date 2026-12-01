// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ e45(e eVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                lg0 lg0Var = new lg0();
                lg0Var.a = true;
                eVar.showAsSheet(twoStepVerificationActivity, lg0Var);
                break;
        }
    }
}
