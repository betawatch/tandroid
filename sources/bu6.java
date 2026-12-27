// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu6 b;

    public /* synthetic */ bu6(fu6 fu6Var, byte b) {
        this.a = b;
        this.b = fu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        fu6 fu6Var = this.b;
        switch (b) {
            case 0:
                fu6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                vu6 vu6Var = fu6Var.w;
                i = ((e) vu6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                vu6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                vu6 vu6Var2 = fu6Var.w;
                vu6Var2.a2(0, true, null, true);
                vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, null));
                break;
            case 3:
                vu6 vu6Var3 = fu6Var.w;
                vu6Var3.a2(0, true, null, true);
                vu6Var3.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, null));
                break;
            default:
                fu6Var.b.setLoading(false);
                break;
        }
    }
}
