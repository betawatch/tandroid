// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;

    public /* synthetic */ ug6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    kh6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), ti0Var);
                    break;
                }
                break;
            case 1:
                kh6Var.r2.h(kh6Var.V1, false);
                kh6Var.g1();
                break;
            case 2:
                HashSet hashSet = kh6Var.s2;
                x51 Y = x51.Y();
                if (Y != null) {
                    w50.w(hashSet.size() == 1 ? qo6.a0(null, null, 2131748785, b03.p((TLRPC.User) hashSet.iterator().next())) : qo6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                z71 z71Var = kh6Var.M2;
                TLRPC.ChatFull P0 = kq7.w1(kh6Var.a).P0(-kh6Var.U1);
                z71Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                break;
            default:
                if (yg2.N(kh6Var.a1())) {
                    if (kh6Var.y2.getParent() != null) {
                        ((ViewGroup) kh6Var.y2.getParent()).removeView(kh6Var.y2);
                    }
                    wb wbVar = kh6Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) kh6Var.F2.getParent()).removeView(kh6Var.F2);
                    }
                    kh6Var.m1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
