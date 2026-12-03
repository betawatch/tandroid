// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k86 b;

    public /* synthetic */ u76(k86 k86Var, byte b) {
        this.a = b;
        this.b = k86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    k86Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), zg0Var);
                    break;
                }
                break;
            case 1:
                k86Var.o2.h(k86Var.S1, false);
                k86Var.f1();
                break;
            case 2:
                HashSet hashSet = k86Var.p2;
                c41 Y = c41.Y();
                if (Y != null) {
                    a10.v(hashSet.size() == 1 ? qf6.a0(null, null, 2131748889, jx2.p((TLRPC.User) hashSet.iterator().next())) : qf6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                b61 b61Var = k86Var.J2;
                TLRPC.ChatFull N0 = ah7.s1(k86Var.a).N0(-k86Var.R1);
                b61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (oe2.N(k86Var.Z0())) {
                    if (k86Var.v2.getParent() != null) {
                        ((ViewGroup) k86Var.v2.getParent()).removeView(k86Var.v2);
                    }
                    tb tbVar = k86Var.C2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) k86Var.C2.getParent()).removeView(k86Var.C2);
                    }
                    k86Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
