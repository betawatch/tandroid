// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ sg6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    ih6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), ti0Var);
                    break;
                }
                break;
            case 1:
                ih6Var.r2.h(ih6Var.V1, false);
                ih6Var.g1();
                break;
            case 2:
                HashSet hashSet = ih6Var.s2;
                w51 Y = w51.Y();
                if (Y != null) {
                    w50.w(hashSet.size() == 1 ? oo6.a0(null, null, 2131748785, a03.p((TLRPC.User) hashSet.iterator().next())) : oo6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                y71 y71Var = ih6Var.M2;
                TLRPC.ChatFull P0 = wp7.w1(ih6Var.a).P0(-ih6Var.U1);
                y71Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                break;
            default:
                if (xg2.N(ih6Var.a1())) {
                    if (ih6Var.y2.getParent() != null) {
                        ((ViewGroup) ih6Var.y2.getParent()).removeView(ih6Var.y2);
                    }
                    wb wbVar = ih6Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) ih6Var.F2.getParent()).removeView(ih6Var.F2);
                    }
                    ih6Var.m1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
