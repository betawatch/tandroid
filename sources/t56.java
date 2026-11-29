// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j66 b;

    public /* synthetic */ t56(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ch0 ch0Var = new ch0();
                    ch0Var.a = true;
                    j66Var.F2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), ch0Var);
                    break;
                }
                break;
            case 1:
                j66Var.s2.h(j66Var.W1, false);
                j66Var.l1();
                break;
            case 2:
                HashSet hashSet = j66Var.t2;
                d41 Y = d41.Y();
                if (Y != null) {
                    b10.v(hashSet.size() == 1 ? nd6.a0(null, null, 2131748865, rw2.p((TLRPC.User) hashSet.iterator().next())) : nd6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                c61 c61Var = j66Var.N2;
                TLRPC.ChatFull O0 = ye7.t1(j66Var.a).O0(-j66Var.V1);
                c61Var.c(Math.max(O0.boosts_unrestrict - O0.boosts_applied, 0), false);
                break;
            default:
                if (de2.N(j66Var.f1())) {
                    if (j66Var.z2.getParent() != null) {
                        ((ViewGroup) j66Var.z2.getParent()).removeView(j66Var.z2);
                    }
                    tb tbVar = j66Var.G2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) j66Var.G2.getParent()).removeView(j66Var.G2);
                    }
                    j66Var.n1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
