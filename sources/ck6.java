// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk6 b;

    public /* synthetic */ ck6(gk6 gk6Var, byte b) {
        this.a = b;
        this.b = gk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        gk6 gk6Var = this.b;
        switch (b) {
            case 0:
                gk6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                yk6 yk6Var = gk6Var.w;
                i = ((e) yk6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                yk6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                yk6 yk6Var2 = gk6Var.w;
                yk6Var2.I1(0, true, null, true);
                yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, null));
                break;
            case 3:
                yk6 yk6Var3 = gk6Var.w;
                yk6Var3.I1(0, true, null, true);
                yk6Var3.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, null));
                break;
            default:
                gk6Var.b.setLoading(false);
                break;
        }
    }
}
