// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nu6 b;

    public /* synthetic */ ju6(nu6 nu6Var, byte b) {
        this.a = b;
        this.b = nu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        nu6 nu6Var = this.b;
        switch (b) {
            case 0:
                nu6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                ev6 ev6Var = nu6Var.w;
                i = ((e) ev6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                ev6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                ev6 ev6Var2 = nu6Var.w;
                ev6Var2.a2(0, true, null, true);
                ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                break;
            case 3:
                ev6 ev6Var3 = nu6Var.w;
                ev6Var3.a2(0, true, null, true);
                ev6Var3.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                break;
            default:
                nu6Var.b.setLoading(false);
                break;
        }
    }
}
