// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko6 b;

    public /* synthetic */ go6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                ko6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                cp6 cp6Var = ko6Var.w;
                i = ((e) cp6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                cp6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                cp6 cp6Var2 = ko6Var.w;
                cp6Var2.T1(0, true, null, true);
                cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                break;
            case 3:
                cp6 cp6Var3 = ko6Var.w;
                cp6Var3.T1(0, true, null, true);
                cp6Var3.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                break;
            default:
                ko6Var.b.setLoading(false);
                break;
        }
    }
}
