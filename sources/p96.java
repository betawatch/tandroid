// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa6 b;

    public /* synthetic */ p96(fa6 fa6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    jh0 jh0Var = new jh0();
                    jh0Var.a = true;
                    fa6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), jh0Var);
                    break;
                }
                break;
            case 1:
                fa6Var.o2.h(fa6Var.S1, false);
                fa6Var.f1();
                break;
            case 2:
                HashSet hashSet = fa6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    k10.v(hashSet.size() == 1 ? kh6.a0(null, null, 2131748881, sx2.p((TLRPC.User) hashSet.iterator().next())) : kh6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                l61 l61Var = fa6Var.J2;
                TLRPC.ChatFull N0 = xi7.s1(fa6Var.a).N0(-fa6Var.R1);
                l61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (we2.N(fa6Var.Z0())) {
                    if (fa6Var.v2.getParent() != null) {
                        ((ViewGroup) fa6Var.v2.getParent()).removeView(fa6Var.v2);
                    }
                    wb wbVar = fa6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) fa6Var.C2.getParent()).removeView(fa6Var.C2);
                    }
                    fa6Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
