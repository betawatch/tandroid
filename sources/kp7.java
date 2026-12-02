// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;

    public /* synthetic */ kp7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, dq7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        lm6 lm6Var;
        eq7[] eq7VarArr;
        iq7 ad;
        byte b = this.a;
        boolean z = false;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.n0();
                break;
            case 1:
                hq7Var.S = null;
                hq7Var.R0(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                d7d d7dVar = launchActivity != null ? launchActivity.g1 : null;
                if ((d7dVar == null || d7dVar.c <= 0) && hq7Var.P != (i = hq7Var.Q)) {
                    hq7Var.P = i;
                    hq7Var.r1(false);
                    break;
                }
                break;
            case 3:
                hq7Var.N0();
                break;
            case 4:
                hq7Var.w1();
                hq7Var.o1(0);
                hq7Var.t1(0, true);
                hq7Var.a1(0);
                hq7Var.Y0(0);
                break;
            case 5:
                hq7Var.w1();
                hq7Var.o1(1);
                hq7Var.t1(1, true);
                hq7Var.a1(1);
                hq7Var.Y0(1);
                break;
            case 6:
                hq7Var.getClass();
                hq7Var.showDialog(new op8((e) hq7Var, 3, true));
                break;
            case 7:
                eq7[] eq7VarArr2 = hq7Var.b;
                kc4 kc4Var = hq7Var.b0;
                ac4[] ac4VarArr = hq7Var.Z;
                if (hq7Var.getParentLayout() != null) {
                    lm6Var = null;
                    for (e eVar : hq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof lm6) {
                            lm6Var = (lm6) eVar;
                        }
                    }
                } else {
                    lm6Var = null;
                }
                boolean z2 = lm6Var != null && lm6Var.c0() == hq7Var;
                boolean z3 = bc4.e(lm6Var) && !bc4.b(hq7Var);
                boolean z4 = z2 && z3;
                kc4Var.c(z3, z4, PhotoViewer.C0() && PhotoViewer.r0().V0(), bc4.l(hq7Var));
                if (!z2 && hq7Var.d0) {
                    kc4Var.b();
                }
                if (z2 && !hq7Var.d0) {
                    for (jq7 jq7Var : hq7Var.f0) {
                        if (jq7Var != null) {
                            jq7Var.h = false;
                        }
                    }
                }
                hq7Var.d0 = z2;
                int i2 = 0;
                boolean z5 = false;
                while (i2 < ac4VarArr.length) {
                    boolean z6 = (z3 && bc4.d(eq7VarArr2[i2].g)) ? true : z;
                    z5 |= z6;
                    if (z6) {
                        jq7 f0 = hq7Var.f0(i2);
                        ?? r12 = eq7VarArr2[i2].g;
                        if (f0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof xa4) && childAt.getHeight() > 0) {
                                    xa4 xa4Var = (xa4) childAt;
                                    if (!xa4Var.P) {
                                        eq7VarArr = eq7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = xa4Var.getAd()) != null && !ad.k) {
                                            ad.k = true;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(f0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        eq7VarArr2 = eq7VarArr;
                                    }
                                }
                                eq7VarArr = eq7VarArr2;
                                eq7VarArr2 = eq7VarArr;
                            }
                        }
                    }
                    hq7Var.v1(i2);
                    ac4VarArr[i2].a.b(z6);
                    ac4VarArr[i2].a.c();
                    i2++;
                    eq7VarArr2 = eq7VarArr2;
                    z = false;
                }
                gl.e3(hq7Var.a0, (z5 || z4) ? 100L : 400L);
                break;
            default:
                hq7Var.I.setVisibility(8);
                break;
        }
    }
}
