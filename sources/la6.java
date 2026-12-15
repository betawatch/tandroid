// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class la6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb6 b;

    public /* synthetic */ la6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bb6 bb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    bb6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), kh0Var);
                    break;
                }
                break;
            case 1:
                bb6Var.o2.h(bb6Var.S1, false);
                bb6Var.f1();
                break;
            case 2:
                HashSet hashSet = bb6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    o40.w(hashSet.size() == 1 ? hi6.a0(null, null, 2131748864, by2.p((TLRPC.User) hashSet.iterator().next())) : hi6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                o61 o61Var = bb6Var.J2;
                TLRPC.ChatFull N0 = lj7.s1(bb6Var.a).N0(-bb6Var.R1);
                o61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (bf2.N(bb6Var.Z0())) {
                    if (bb6Var.v2.getParent() != null) {
                        ((ViewGroup) bb6Var.v2.getParent()).removeView(bb6Var.v2);
                    }
                    wb wbVar = bb6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) bb6Var.C2.getParent()).removeView(bb6Var.C2);
                    }
                    bb6Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
