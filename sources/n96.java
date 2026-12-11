// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da6 b;

    public /* synthetic */ n96(da6 da6Var, byte b) {
        this.a = b;
        this.b = da6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    da6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), kh0Var);
                    break;
                }
                break;
            case 1:
                da6Var.o2.h(da6Var.S1, false);
                da6Var.f1();
                break;
            case 2:
                HashSet hashSet = da6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    j10.v(hashSet.size() == 1 ? jh6.a0(null, null, 2131748873, px2.p((TLRPC.User) hashSet.iterator().next())) : jh6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                l61 l61Var = da6Var.J2;
                TLRPC.ChatFull N0 = li7.s1(da6Var.a).N0(-da6Var.R1);
                l61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (ve2.N(da6Var.Z0())) {
                    if (da6Var.v2.getParent() != null) {
                        ((ViewGroup) da6Var.v2.getParent()).removeView(da6Var.v2);
                    }
                    vb vbVar = da6Var.C2;
                    if (vbVar != null && vbVar.getParent() != null) {
                        ((ViewGroup) da6Var.C2.getParent()).removeView(da6Var.C2);
                    }
                    da6Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
