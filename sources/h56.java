// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class h56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u56 b;

    public /* synthetic */ h56(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    u56Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), th0Var);
                    break;
                }
                break;
            case 1:
                u56Var.r2.h(u56Var.V1, false);
                u56Var.g1();
                break;
            case 2:
                HashSet hashSet = u56Var.s2;
                d41 Y = d41.Y();
                if (Y != null) {
                    b50.w(hashSet.size() == 1 ? md6.a0(null, null, 2131748785, wu2.n((w8d) hashSet.iterator().next())) : md6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                e61 e61Var = u56Var.M2;
                nlb P0 = rd7.w1(u56Var.a).P0(-u56Var.U1);
                e61Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                break;
            default:
                if (lc2.N(u56Var.a1())) {
                    if (u56Var.y2.getParent() != null) {
                        ((ViewGroup) u56Var.y2.getParent()).removeView(u56Var.y2);
                    }
                    wb wbVar = u56Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) u56Var.F2.getParent()).removeView(u56Var.F2);
                    }
                    u56Var.m1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
