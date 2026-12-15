// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un6 b;

    public /* synthetic */ pn6(un6 un6Var, byte b) {
        this.a = b;
        this.b = un6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        un6 un6Var = this.b;
        switch (b) {
            case 0:
                un6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                ko6 ko6Var = un6Var.w;
                i = ((e) ko6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                ko6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                ko6 ko6Var2 = un6Var.w;
                ko6Var2.L1(0, true, null, true);
                ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, null));
                break;
            case 3:
                ko6 ko6Var3 = un6Var.w;
                ko6Var3.L1(0, true, null, true);
                ko6Var3.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, null));
                break;
            default:
                un6Var.b.setLoading(false);
                break;
        }
    }
}
