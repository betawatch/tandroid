// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u86 b;

    public /* synthetic */ d86(u86 u86Var, byte b) {
        this.a = b;
        this.b = u86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u86 u86Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    u86Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), zg0Var);
                    break;
                }
                break;
            case 1:
                u86Var.o2.h(u86Var.S1, false);
                u86Var.f1();
                break;
            case 2:
                HashSet hashSet = u86Var.p2;
                c41 Y = c41.Y();
                if (Y != null) {
                    a10.v(hashSet.size() == 1 ? ag6.a0(null, null, 2131748889, ix2.p((TLRPC.User) hashSet.iterator().next())) : ag6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                b61 b61Var = u86Var.J2;
                TLRPC.ChatFull N0 = kh7.s1(u86Var.a).N0(-u86Var.R1);
                b61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (ne2.N(u86Var.Z0())) {
                    if (u86Var.v2.getParent() != null) {
                        ((ViewGroup) u86Var.v2.getParent()).removeView(u86Var.v2);
                    }
                    tb tbVar = u86Var.C2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) u86Var.C2.getParent()).removeView(u86Var.C2);
                    }
                    u86Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
