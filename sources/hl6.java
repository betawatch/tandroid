// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml6 b;

    public /* synthetic */ hl6(ml6 ml6Var, byte b) {
        this.a = b;
        this.b = ml6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ml6 ml6Var = this.b;
        switch (b) {
            case 0:
                ml6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                dm6 dm6Var = ml6Var.w;
                i = ((e) dm6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                dm6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                dm6 dm6Var2 = ml6Var.w;
                dm6Var2.J1(0, true, null, true);
                dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, null));
                break;
            case 3:
                dm6 dm6Var3 = ml6Var.w;
                dm6Var3.J1(0, true, null, true);
                dm6Var3.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, null));
                break;
            default:
                ml6Var.b.setLoading(false);
                break;
        }
    }
}
