// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qb6 b;

    public /* synthetic */ ab6(qb6 qb6Var, byte b) {
        this.a = b;
        this.b = qb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qb6 qb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    qb6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), kh0Var);
                    break;
                }
                break;
            case 1:
                qb6Var.o2.h(qb6Var.S1, false);
                qb6Var.g1();
                break;
            case 2:
                HashSet hashSet = qb6Var.p2;
                j41 Y = j41.Y();
                if (Y != null) {
                    o40.w(hashSet.size() == 1 ? wi6.a0(null, null, 2131748815, yx2.p((TLRPC.User) hashSet.iterator().next())) : wi6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                l61 l61Var = qb6Var.J2;
                TLRPC.ChatFull N0 = pk7.u1(qb6Var.a).N0(-qb6Var.R1);
                l61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (bf2.N(qb6Var.a1())) {
                    if (qb6Var.v2.getParent() != null) {
                        ((ViewGroup) qb6Var.v2.getParent()).removeView(qb6Var.v2);
                    }
                    wb wbVar = qb6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) qb6Var.C2.getParent()).removeView(qb6Var.C2);
                    }
                    qb6Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
