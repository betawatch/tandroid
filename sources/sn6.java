// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn6 b;

    public /* synthetic */ sn6(xn6 xn6Var, byte b) {
        this.a = b;
        this.b = xn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        xn6 xn6Var = this.b;
        switch (b) {
            case 0:
                xn6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                no6 no6Var = xn6Var.w;
                i = ((e) no6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                no6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                no6 no6Var2 = xn6Var.w;
                no6Var2.L1(0, true, null, true);
                no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, null));
                break;
            case 3:
                no6 no6Var3 = xn6Var.w;
                no6Var3.L1(0, true, null, true);
                no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, null));
                break;
            default:
                xn6Var.b.setLoading(false);
                break;
        }
    }
}
