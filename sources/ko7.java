// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;

    public /* synthetic */ ko7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, ap7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ol6 ol6Var;
        bp7[] bp7VarArr;
        fp7 ad;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.R = null;
                ep7Var.I0(2, true);
                break;
            case 1:
                LaunchActivity launchActivity = LaunchActivity.H1;
                y5d y5dVar = launchActivity != null ? launchActivity.g1 : null;
                if ((y5dVar == null || y5dVar.c <= 0) && ep7Var.O != (i = ep7Var.P)) {
                    ep7Var.O = i;
                    ep7Var.b1(false);
                    break;
                }
                break;
            case 2:
                bp7[] bp7VarArr2 = ep7Var.b;
                pb4 pb4Var = ep7Var.a0;
                fb4[] fb4VarArr = ep7Var.Y;
                if (ep7Var.getParentLayout() != null) {
                    ol6Var = null;
                    for (e eVar : ep7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof ol6) {
                            ol6Var = (ol6) eVar;
                        }
                    }
                } else {
                    ol6Var = null;
                }
                boolean z3 = ol6Var != null && ol6Var.b0() == ep7Var;
                boolean z4 = gb4.e(ol6Var) && !gb4.b(ep7Var);
                boolean z5 = z3 && z4;
                pb4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), gb4.l(ep7Var));
                if (!z3 && ep7Var.c0) {
                    pb4Var.b();
                }
                if (z3 && !ep7Var.c0) {
                    for (gp7 gp7Var : ep7Var.d0) {
                        if (gp7Var != null) {
                            gp7Var.h = false;
                        }
                    }
                }
                ep7Var.c0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < fb4VarArr.length) {
                    boolean z7 = (z4 && gb4.d(bp7VarArr2[i2].f)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        gp7 e0 = ep7Var.e0(i2);
                        ?? r12 = bp7VarArr2[i2].f;
                        if (e0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof ca4) && childAt.getHeight() > 0) {
                                    ca4 ca4Var = (ca4) childAt;
                                    boolean z8 = z2;
                                    if (!ca4Var.P) {
                                        bp7VarArr = bp7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = ca4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(e0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        bp7VarArr2 = bp7VarArr;
                                        z2 = true;
                                    }
                                }
                                bp7VarArr = bp7VarArr2;
                                bp7VarArr2 = bp7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    ep7Var.d1(i2);
                    fb4VarArr[i2].a.b(z7);
                    fb4VarArr[i2].a.c();
                    i2++;
                    bp7VarArr2 = bp7VarArr2;
                    z = false;
                    z2 = true;
                }
                hl.e3(ep7Var.Z, (z6 || z5) ? 100L : 400L);
                break;
            case 3:
                ep7Var.E0();
                break;
            case 4:
                ep7Var.H.setVisibility(8);
                break;
            case 5:
                ep7Var.getClass();
                ep7Var.showDialog(new io8((e) ep7Var, 3, true));
                break;
            default:
                ep7Var.k0();
                break;
        }
    }
}
