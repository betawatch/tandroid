// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh6 b;

    public /* synthetic */ bh6(rh6 rh6Var, byte b) {
        this.a = b;
        this.b = rh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rh6 rh6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    rh6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), wi0Var);
                    break;
                }
                break;
            case 1:
                rh6Var.r2.h(rh6Var.V1, false);
                rh6Var.g1();
                break;
            case 2:
                HashSet hashSet = rh6Var.s2;
                d61 Y = d61.Y();
                if (Y != null) {
                    y50.w(hashSet.size() == 1 ? xo6.a0(null, null, 2131748782, j03.p((TLRPC.User) hashSet.iterator().next())) : xo6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                f81 f81Var = rh6Var.M2;
                TLRPC.ChatFull O0 = pq7.v1(rh6Var.a).O0(-rh6Var.U1);
                f81Var.c(Math.max(O0.boosts_unrestrict - O0.boosts_applied, 0), false);
                break;
            default:
                if (hh2.N(rh6Var.a1())) {
                    if (rh6Var.y2.getParent() != null) {
                        ((ViewGroup) rh6Var.y2.getParent()).removeView(rh6Var.y2);
                    }
                    wb wbVar = rh6Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) rh6Var.F2.getParent()).removeView(rh6Var.F2);
                    }
                    rh6Var.m1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
