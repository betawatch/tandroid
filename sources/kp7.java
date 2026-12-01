// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq7 b;

    public /* synthetic */ kp7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, cq7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        mm6 mm6Var;
        dq7[] dq7VarArr;
        hq7 ad;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.R = null;
                gq7Var.K0(2, true);
                break;
            case 1:
                LaunchActivity launchActivity = LaunchActivity.H1;
                c7d c7dVar = launchActivity != null ? launchActivity.g1 : null;
                if ((c7dVar == null || c7dVar.c <= 0) && gq7Var.O != (i = gq7Var.P)) {
                    gq7Var.O = i;
                    gq7Var.d1(false);
                    break;
                }
                break;
            case 2:
                dq7[] dq7VarArr2 = gq7Var.b;
                lc4 lc4Var = gq7Var.a0;
                bc4[] bc4VarArr = gq7Var.Y;
                if (gq7Var.getParentLayout() != null) {
                    mm6Var = null;
                    for (e eVar : gq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof mm6) {
                            mm6Var = (mm6) eVar;
                        }
                    }
                } else {
                    mm6Var = null;
                }
                boolean z3 = mm6Var != null && mm6Var.b0() == gq7Var;
                boolean z4 = cc4.e(mm6Var) && !cc4.b(gq7Var);
                boolean z5 = z3 && z4;
                lc4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), cc4.l(gq7Var));
                if (!z3 && gq7Var.c0) {
                    lc4Var.b();
                }
                if (z3 && !gq7Var.c0) {
                    for (iq7 iq7Var : gq7Var.d0) {
                        if (iq7Var != null) {
                            iq7Var.h = false;
                        }
                    }
                }
                gq7Var.c0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < bc4VarArr.length) {
                    boolean z7 = (z4 && cc4.d(dq7VarArr2[i2].f)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        iq7 e0 = gq7Var.e0(i2);
                        ?? r12 = dq7VarArr2[i2].f;
                        if (e0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof ya4) && childAt.getHeight() > 0) {
                                    ya4 ya4Var = (ya4) childAt;
                                    boolean z8 = z2;
                                    if (!ya4Var.P) {
                                        dq7VarArr = dq7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = ya4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(e0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        dq7VarArr2 = dq7VarArr;
                                        z2 = true;
                                    }
                                }
                                dq7VarArr = dq7VarArr2;
                                dq7VarArr2 = dq7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    gq7Var.f1(i2);
                    bc4VarArr[i2].a.b(z7);
                    bc4VarArr[i2].a.c();
                    i2++;
                    dq7VarArr2 = dq7VarArr2;
                    z = false;
                    z2 = true;
                }
                gl.e3(gq7Var.Z, (z6 || z5) ? 100L : 400L);
                break;
            case 3:
                gq7Var.G0();
                break;
            case 4:
                gq7Var.H.setVisibility(8);
                break;
            case 5:
                gq7Var.getClass();
                gq7Var.showDialog(new np8((e) gq7Var, 3, true));
                break;
            default:
                gq7Var.k0();
                break;
        }
    }
}
