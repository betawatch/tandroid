// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z76 b;

    public /* synthetic */ m76(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    z76Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), uh0Var);
                    break;
                }
                break;
            case 1:
                z76Var.r2.h(z76Var.V1, false);
                z76Var.g1();
                break;
            case 2:
                HashSet hashSet = z76Var.s2;
                j41 Y = j41.Y();
                if (Y != null) {
                    c50.w(hashSet.size() == 1 ? rf6.a0(null, null, 2131748785, uv2.n((s8d) hashSet.iterator().next())) : rf6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                k61 k61Var = z76Var.M2;
                lqb P0 = gg7.w1(z76Var.a).P0(-z76Var.U1);
                k61Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                break;
            default:
                if (gd2.N(z76Var.a1())) {
                    if (z76Var.y2.getParent() != null) {
                        ((ViewGroup) z76Var.y2.getParent()).removeView(z76Var.y2);
                    }
                    wb wbVar = z76Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) z76Var.F2.getParent()).removeView(z76Var.F2);
                    }
                    z76Var.m1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
