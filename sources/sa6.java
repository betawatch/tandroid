// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gb6 b;

    public /* synthetic */ sa6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    gb6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), ai0Var);
                    break;
                }
                break;
            case 1:
                gb6Var.r2.h(gb6Var.V1, false);
                gb6Var.g1();
                break;
            case 2:
                HashSet hashSet = gb6Var.s2;
                u41 Y = u41.Y();
                if (Y != null) {
                    h50.w(hashSet.size() == 1 ? ki6.a0(null, null, 2131748785, hx2.n((qzc) hashSet.iterator().next())) : ki6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                v61 v61Var = gb6Var.M2;
                vub P0 = gj7.w1(gb6Var.a).P0(-gb6Var.U1);
                v61Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                break;
            default:
                if (pe2.N(gb6Var.a1())) {
                    if (gb6Var.y2.getParent() != null) {
                        ((ViewGroup) gb6Var.y2.getParent()).removeView(gb6Var.y2);
                    }
                    ub ubVar = gb6Var.F2;
                    if (ubVar != null && ubVar.getParent() != null) {
                        ((ViewGroup) gb6Var.F2.getParent()).removeView(gb6Var.F2);
                    }
                    gb6Var.m1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
