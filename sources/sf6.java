// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig6 b;

    public /* synthetic */ sf6(ig6 ig6Var, byte b) {
        this.a = b;
        this.b = ig6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    vh0 vh0Var = new vh0();
                    vh0Var.a = true;
                    ig6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), vh0Var);
                    break;
                }
                break;
            case 1:
                ig6Var.r2.h(ig6Var.V1, false);
                ig6Var.f1();
                break;
            case 2:
                HashSet hashSet = ig6Var.s2;
                d51 Y = d51.Y();
                if (Y != null) {
                    y40.w(hashSet.size() == 1 ? on6.a0(null, null, 2131748828, gz2.p((TLRPC.User) hashSet.iterator().next())) : on6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                f71 f71Var = ig6Var.M2;
                TLRPC.ChatFull N0 = ep7.s1(ig6Var.a).N0(-ig6Var.U1);
                f71Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (dg2.N(ig6Var.Z0())) {
                    if (ig6Var.y2.getParent() != null) {
                        ((ViewGroup) ig6Var.y2.getParent()).removeView(ig6Var.y2);
                    }
                    wb wbVar = ig6Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) ig6Var.F2.getParent()).removeView(ig6Var.F2);
                    }
                    ig6Var.m1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
