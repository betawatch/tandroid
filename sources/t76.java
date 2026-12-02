// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j86 b;

    public /* synthetic */ t76(j86 j86Var, byte b) {
        this.a = b;
        this.b = j86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j86 j86Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    j86Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), yg0Var);
                    break;
                }
                break;
            case 1:
                j86Var.o2.h(j86Var.S1, false);
                j86Var.f1();
                break;
            case 2:
                HashSet hashSet = j86Var.p2;
                b41 Y = b41.Y();
                if (Y != null) {
                    z00.v(hashSet.size() == 1 ? pf6.a0(null, null, 2131748889, ix2.p((TLRPC.User) hashSet.iterator().next())) : pf6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                a61 a61Var = j86Var.J2;
                TLRPC.ChatFull N0 = zg7.s1(j86Var.a).N0(-j86Var.R1);
                a61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (ne2.N(j86Var.Z0())) {
                    if (j86Var.v2.getParent() != null) {
                        ((ViewGroup) j86Var.v2.getParent()).removeView(j86Var.v2);
                    }
                    tb tbVar = j86Var.C2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) j86Var.C2.getParent()).removeView(j86Var.C2);
                    }
                    j86Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
