// default package

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za6 b;

    public /* synthetic */ ja6(za6 za6Var, byte b) {
        this.a = b;
        this.b = za6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        za6 za6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    za6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), kh0Var);
                    break;
                }
                break;
            case 1:
                za6Var.o2.h(za6Var.S1, false);
                za6Var.f1();
                break;
            case 2:
                HashSet hashSet = za6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    o40.w(hashSet.size() == 1 ? fi6.a0(null, null, 2131748864, by2.p((TLRPC.User) hashSet.iterator().next())) : fi6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size())), Y, R.raw.voip_invite, 36);
                    break;
                }
                break;
            case 3:
                o61 o61Var = za6Var.J2;
                TLRPC.ChatFull N0 = ij7.s1(za6Var.a).N0(-za6Var.R1);
                o61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                break;
            default:
                if (bf2.N(za6Var.Z0())) {
                    if (za6Var.v2.getParent() != null) {
                        ((ViewGroup) za6Var.v2.getParent()).removeView(za6Var.v2);
                    }
                    wb wbVar = za6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) za6Var.C2.getParent()).removeView(za6Var.C2);
                    }
                    za6Var.j1.setPadding(0, 0, 0, 0);
                    break;
                }
                break;
        }
    }
}
