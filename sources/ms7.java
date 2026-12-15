// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;

    public /* synthetic */ ms7(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, it7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        zp6 zp6Var;
        jt7[] jt7VarArr;
        ot7 ad;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.y0();
                break;
            case 1:
                nt7Var.S = null;
                nt7Var.t1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                ncd ncdVar = launchActivity != null ? launchActivity.g1 : null;
                if ((ncdVar == null || ncdVar.c <= 0) && nt7Var.P != (i = nt7Var.Q)) {
                    nt7Var.P = i;
                    nt7Var.a2(false);
                    break;
                }
                break;
            case 3:
                nt7Var.T1();
                break;
            case 4:
                nt7Var.m1();
                break;
            case 5:
                nt7Var.f2();
                nt7Var.W1(0);
                nt7Var.c2(0, true);
                nt7Var.E1(0);
                nt7Var.C1(0);
                break;
            case 6:
                nt7Var.f2();
                nt7Var.W1(1);
                nt7Var.c2(1, true);
                nt7Var.E1(1);
                nt7Var.C1(1);
                break;
            case 7:
                nt7Var.getClass();
                nt7Var.showDialog(new st8((e) nt7Var, 3, true));
                break;
            case 8:
                nt7Var.K0();
                break;
            case 9:
                jt7[] jt7VarArr2 = nt7Var.b;
                ne4 ne4Var = nt7Var.b0;
                de4[] de4VarArr = nt7Var.Z;
                if (nt7Var.getParentLayout() != null) {
                    zp6Var = null;
                    for (e eVar : nt7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof zp6) {
                            zp6Var = (zp6) eVar;
                        }
                    }
                } else {
                    zp6Var = null;
                }
                boolean z3 = zp6Var != null && zp6Var.d0() == nt7Var;
                boolean z4 = ee4.e(zp6Var) && !ee4.b(nt7Var);
                boolean z5 = z3 && z4;
                ne4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), ee4.l(nt7Var));
                if (!z3 && nt7Var.d0) {
                    ne4Var.b();
                }
                if (z3 && !nt7Var.d0) {
                    for (pt7 pt7Var : nt7Var.s0) {
                        if (pt7Var != null) {
                            pt7Var.h = false;
                        }
                    }
                }
                nt7Var.d0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < de4VarArr.length) {
                    boolean z7 = (z4 && ee4.d(jt7VarArr2[i2].g)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        pt7 h0 = nt7Var.h0(i2);
                        ?? r12 = jt7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof pc4) && childAt.getHeight() > 0) {
                                    pc4 pc4Var = (pc4) childAt;
                                    boolean z8 = z2;
                                    if (!pc4Var.P) {
                                        jt7VarArr = jt7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = pc4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        jt7VarArr2 = jt7VarArr;
                                        z2 = true;
                                    }
                                }
                                jt7VarArr = jt7VarArr2;
                                jt7VarArr2 = jt7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    nt7Var.e2(i2);
                    de4VarArr[i2].a.b(z7);
                    de4VarArr[i2].a.c();
                    i2++;
                    jt7VarArr2 = jt7VarArr2;
                    z = false;
                    z2 = true;
                }
                bm.g3(nt7Var.a0, (z6 || z5) ? 100L : 400L);
                break;
            case 10:
                jt7[] jt7VarArr3 = nt7Var.b;
                if (nt7Var.w0) {
                    nt7Var.w0 = false;
                    nt7Var.Z1(jt7VarArr3[0]);
                    nt7Var.Z1(jt7VarArr3[1]);
                    break;
                }
                break;
            case 11:
                nt7Var.o1();
                break;
            case 12:
                nt7Var.n0(false);
                break;
            case 13:
                if (nt7Var.q0) {
                    nt7Var.q0 = false;
                    nt7Var.p0 = false;
                    nt7Var.Z1(nt7Var.b[0]);
                    break;
                }
                break;
            case 14:
                nt7Var.getClass();
                nt7Var.presentFragment(new mu7(new yl4((Object) nt7Var, (byte) 20)));
                break;
            case 15:
                nt7Var.m0(true);
                break;
            case 16:
                nt7Var.m0(false);
                break;
            case 17:
                jt7[] jt7VarArr4 = nt7Var.b;
                if (nt7Var.i0 != 0) {
                    nt7Var.i0 = (byte) 0;
                    nt7Var.Z1(jt7VarArr4[1]);
                    HashSet hashSet = nt7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(nt7Var.V1())) {
                            nt7Var.n0 = null;
                            break;
                        } else {
                            it7 it7Var = jt7VarArr4[1].g;
                            if (it7Var == null) {
                                nt7Var.n0 = null;
                                break;
                            } else {
                                it7Var.animate().cancel();
                                it7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(f73.g).withEndAction(new gl7(nt7Var, it7Var, (byte) 11)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                nt7Var.I.setVisibility(8);
                break;
        }
    }
}
