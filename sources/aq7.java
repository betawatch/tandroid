// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;

    public /* synthetic */ aq7(xq7 xq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, tq7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        gn6 gn6Var;
        uq7[] uq7VarArr;
        yq7 ad;
        byte b = this.a;
        boolean z = false;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.n0();
                break;
            case 1:
                xq7Var.S = null;
                xq7Var.S0(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                b8d b8dVar = launchActivity != null ? launchActivity.g1 : null;
                if ((b8dVar == null || b8dVar.c <= 0) && xq7Var.P != (i = xq7Var.Q)) {
                    xq7Var.P = i;
                    xq7Var.s1(false);
                    break;
                }
                break;
            case 3:
                xq7Var.O0();
                break;
            case 4:
                xq7Var.x1();
                xq7Var.p1(0);
                xq7Var.u1(0, true);
                xq7Var.b1(0);
                xq7Var.Z0(0);
                break;
            case 5:
                xq7Var.x1();
                xq7Var.p1(1);
                xq7Var.u1(1, true);
                xq7Var.b1(1);
                xq7Var.Z0(1);
                break;
            case 6:
                xq7Var.getClass();
                xq7Var.showDialog(new dq8((e) xq7Var, 3, true));
                break;
            case 7:
                uq7[] uq7VarArr2 = xq7Var.b;
                gd4 gd4Var = xq7Var.b0;
                vc4[] vc4VarArr = xq7Var.Z;
                if (xq7Var.getParentLayout() != null) {
                    gn6Var = null;
                    for (e eVar : xq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof gn6) {
                            gn6Var = (gn6) eVar;
                        }
                    }
                } else {
                    gn6Var = null;
                }
                boolean z2 = gn6Var != null && gn6Var.c0() == xq7Var;
                boolean z3 = wc4.e(gn6Var) && !wc4.b(xq7Var);
                boolean z4 = z2 && z3;
                gd4Var.c(z3, z4, PhotoViewer.C0() && PhotoViewer.r0().V0(), wc4.l(xq7Var));
                if (!z2 && xq7Var.d0) {
                    gd4Var.b();
                }
                if (z2 && !xq7Var.d0) {
                    for (zq7 zq7Var : xq7Var.f0) {
                        if (zq7Var != null) {
                            zq7Var.h = false;
                        }
                    }
                }
                xq7Var.d0 = z2;
                int i2 = 0;
                boolean z5 = false;
                while (i2 < vc4VarArr.length) {
                    boolean z6 = (z3 && wc4.d(uq7VarArr2[i2].g)) ? true : z;
                    z5 |= z6;
                    if (z6) {
                        zq7 f0 = xq7Var.f0(i2);
                        ?? r12 = uq7VarArr2[i2].g;
                        if (f0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof sb4) && childAt.getHeight() > 0) {
                                    sb4 sb4Var = (sb4) childAt;
                                    if (!sb4Var.P) {
                                        uq7VarArr = uq7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = sb4Var.getAd()) != null && !ad.k) {
                                            ad.k = true;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(f0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        uq7VarArr2 = uq7VarArr;
                                    }
                                }
                                uq7VarArr = uq7VarArr2;
                                uq7VarArr2 = uq7VarArr;
                            }
                        }
                    }
                    xq7Var.w1(i2);
                    vc4VarArr[i2].a.b(z6);
                    vc4VarArr[i2].a.c();
                    i2++;
                    uq7VarArr2 = uq7VarArr2;
                    z = false;
                }
                pl.f3(xq7Var.a0, (z5 || z4) ? 100L : 400L);
                break;
            default:
                xq7Var.I.setVisibility(8);
                break;
        }
    }
}
