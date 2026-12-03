// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i86 b;

    public /* synthetic */ s76(i86 i86Var, byte b) {
        this.a = b;
        this.b = i86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i86 i86Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    i86Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), yg0Var);
                    break;
                }
                break;
            case 1:
                i86Var.o2.h(i86Var.S1, false);
                i86Var.f1();
                break;
            case 2:
                HashSet hashSet = i86Var.p2;
                b41 Y = b41.Y();
                if (Y != null) {
                    z00.v(hashSet.size() == 1 ? of6.a0(null, null, 2131748889, ix2.p((TLRPC.User) hashSet.iterator().next())) : of6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                a61 a61Var = i86Var.J2;
                TLRPC.ChatFull N0 = yg7.s1(i86Var.a).N0(-i86Var.R1);
                a61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (ne2.N(i86Var.Z0())) {
                    if (i86Var.v2.getParent() != null) {
                        ((ViewGroup) i86Var.v2.getParent()).removeView(i86Var.v2);
                    }
                    tb tbVar = i86Var.C2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) i86Var.C2.getParent()).removeView(i86Var.C2);
                    }
                    i86Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
