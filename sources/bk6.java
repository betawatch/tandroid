// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk6 b;

    public /* synthetic */ bk6(fk6 fk6Var, byte b) {
        this.a = b;
        this.b = fk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                fk6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                xk6 xk6Var = fk6Var.w;
                i = ((e) xk6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                xk6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                xk6 xk6Var2 = fk6Var.w;
                xk6Var2.J1(0, true, null, true);
                xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, null));
                break;
            case 3:
                xk6 xk6Var3 = fk6Var.w;
                xk6Var3.J1(0, true, null, true);
                xk6Var3.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, null));
                break;
            default:
                fk6Var.b.setLoading(false);
                break;
        }
    }
}
