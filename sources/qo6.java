// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo6 b;

    public /* synthetic */ qo6(uo6 uo6Var, byte b) {
        this.a = b;
        this.b = uo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        uo6 uo6Var = this.b;
        switch (b) {
            case 0:
                uo6Var.o();
                break;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                kp6 kp6Var = uo6Var.w;
                i = ((e) kp6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                kp6Var.presentFragment(premiumPreviewFragment);
                break;
            case 2:
                kp6 kp6Var2 = uo6Var.w;
                kp6Var2.a2(0, true, null, true);
                kp6Var2.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, null));
                break;
            case 3:
                kp6 kp6Var3 = uo6Var.w;
                kp6Var3.a2(0, true, null, true);
                kp6Var3.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, null));
                break;
            default:
                uo6Var.b.setLoading(false);
                break;
        }
    }
}
