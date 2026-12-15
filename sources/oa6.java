// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb6 b;

    public /* synthetic */ oa6(eb6 eb6Var, byte b) {
        this.a = b;
        this.b = eb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eb6 eb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    eb6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), kh0Var);
                    break;
                }
                break;
            case 1:
                eb6Var.o2.h(eb6Var.S1, false);
                eb6Var.f1();
                break;
            case 2:
                HashSet hashSet = eb6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    o40.w(hashSet.size() == 1 ? ki6.a0(null, null, 2131748864, by2.p((TLRPC.User) hashSet.iterator().next())) : ki6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                o61 o61Var = eb6Var.J2;
                TLRPC.ChatFull N0 = oj7.s1(eb6Var.a).N0(-eb6Var.R1);
                o61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (bf2.N(eb6Var.Z0())) {
                    if (eb6Var.v2.getParent() != null) {
                        ((ViewGroup) eb6Var.v2.getParent()).removeView(eb6Var.v2);
                    }
                    wb wbVar = eb6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) eb6Var.C2.getParent()).removeView(eb6Var.C2);
                    }
                    eb6Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
