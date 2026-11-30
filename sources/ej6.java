// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj6 b;

    public /* synthetic */ ej6(jj6 jj6Var, byte b) {
        this.a = b;
        this.b = jj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                jj6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                ak6 ak6Var = jj6Var.w;
                i = ((e) ak6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                ak6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                ak6 ak6Var2 = jj6Var.w;
                ak6Var2.I1(0, true, null, true);
                ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, null));
                break;
            case 3:
                ak6 ak6Var3 = jj6Var.w;
                ak6Var3.I1(0, true, null, true);
                ak6Var3.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, null));
                break;
            default:
                jj6Var.b.setLoading(false);
                break;
        }
    }
}
