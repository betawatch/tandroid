// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb6 b;

    public /* synthetic */ ma6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cb6 cb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    cb6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), kh0Var);
                    break;
                }
                break;
            case 1:
                cb6Var.o2.h(cb6Var.S1, false);
                cb6Var.f1();
                break;
            case 2:
                HashSet hashSet = cb6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    o40.w(hashSet.size() == 1 ? ii6.a0(null, null, 2131748864, by2.p((TLRPC.User) hashSet.iterator().next())) : ii6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                o61 o61Var = cb6Var.J2;
                TLRPC.ChatFull N0 = mj7.s1(cb6Var.a).N0(-cb6Var.R1);
                o61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (bf2.N(cb6Var.Z0())) {
                    if (cb6Var.v2.getParent() != null) {
                        ((ViewGroup) cb6Var.v2.getParent()).removeView(cb6Var.v2);
                    }
                    wb wbVar = cb6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) cb6Var.C2.getParent()).removeView(cb6Var.C2);
                    }
                    cb6Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
