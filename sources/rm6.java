// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm6 b;

    public /* synthetic */ rm6(wm6 wm6Var, byte b) {
        this.a = b;
        this.b = wm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        wm6 wm6Var = this.b;
        switch (b) {
            case 0:
                wm6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                nn6 nn6Var = wm6Var.w;
                i = ((e) nn6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                nn6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                nn6 nn6Var2 = wm6Var.w;
                nn6Var2.L1(0, true, null, true);
                nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, null));
                break;
            case 3:
                nn6 nn6Var3 = wm6Var.w;
                nn6Var3.L1(0, true, null, true);
                nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, null));
                break;
            default:
                wm6Var.b.setLoading(false);
                break;
        }
    }
}
