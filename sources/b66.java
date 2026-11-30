// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s66 b;

    public /* synthetic */ b66(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    s66Var.F2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), bg0Var);
                    break;
                }
                break;
            case 1:
                s66Var.s2.h(s66Var.W1, false);
                s66Var.l1();
                break;
            case 2:
                HashSet hashSet = s66Var.t2;
                e31 Y = e31.Y();
                if (Y != null) {
                    b00.v(hashSet.size() == 1 ? xd6.a0(null, null, 2131748889, wv2.p((TLRPC.User) hashSet.iterator().next())) : xd6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                d51 d51Var = s66Var.N2;
                TLRPC.ChatFull N0 = ef7.s1(s66Var.a).N0(-s66Var.V1);
                d51Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (gd2.N(s66Var.f1())) {
                    if (s66Var.z2.getParent() != null) {
                        ((ViewGroup) s66Var.z2.getParent()).removeView(s66Var.z2);
                    }
                    tb tbVar = s66Var.G2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) s66Var.G2.getParent()).removeView(s66Var.G2);
                    }
                    s66Var.n1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
