// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms7 b;

    public /* synthetic */ mr7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, hs7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        bp6 bp6Var;
        is7[] is7VarArr;
        ns7 ad;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.y0();
                break;
            case 1:
                ms7Var.S = null;
                ms7Var.u1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                iad iadVar = launchActivity != null ? launchActivity.g1 : null;
                if ((iadVar == null || iadVar.c <= 0) && ms7Var.P != (i = ms7Var.Q)) {
                    ms7Var.P = i;
                    ms7Var.b2(false);
                    break;
                }
                break;
            case 3:
                ms7Var.U1();
                break;
            case 4:
                ms7Var.n1();
                break;
            case 5:
                ms7Var.g2();
                ms7Var.X1(0);
                ms7Var.d2(0, true);
                ms7Var.F1(0);
                ms7Var.D1(0);
                break;
            case 6:
                ms7Var.g2();
                ms7Var.X1(1);
                ms7Var.d2(1, true);
                ms7Var.F1(1);
                ms7Var.D1(1);
                break;
            case 7:
                ms7Var.getClass();
                ms7Var.showDialog(new os8((e) ms7Var, 3, true));
                break;
            case 8:
                ms7Var.K0();
                break;
            case 9:
                is7[] is7VarArr2 = ms7Var.b;
                wd4 wd4Var = ms7Var.b0;
                md4[] md4VarArr = ms7Var.Z;
                if (ms7Var.getParentLayout() != null) {
                    bp6Var = null;
                    for (e eVar : ms7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof bp6) {
                            bp6Var = (bp6) eVar;
                        }
                    }
                } else {
                    bp6Var = null;
                }
                boolean z3 = bp6Var != null && bp6Var.d0() == ms7Var;
                boolean z4 = nd4.e(bp6Var) && !nd4.b(ms7Var);
                boolean z5 = z3 && z4;
                wd4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), nd4.l(ms7Var));
                if (!z3 && ms7Var.d0) {
                    wd4Var.b();
                }
                if (z3 && !ms7Var.d0) {
                    for (os7 os7Var : ms7Var.s0) {
                        if (os7Var != null) {
                            os7Var.h = false;
                        }
                    }
                }
                ms7Var.d0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < md4VarArr.length) {
                    boolean z7 = (z4 && nd4.d(is7VarArr2[i2].g)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        os7 h0 = ms7Var.h0(i2);
                        ?? r12 = is7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof yb4) && childAt.getHeight() > 0) {
                                    yb4 yb4Var = (yb4) childAt;
                                    boolean z8 = z2;
                                    if (!yb4Var.P) {
                                        is7VarArr = is7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = yb4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        is7VarArr2 = is7VarArr;
                                        z2 = true;
                                    }
                                }
                                is7VarArr = is7VarArr2;
                                is7VarArr2 = is7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    ms7Var.f2(i2);
                    md4VarArr[i2].a.b(z7);
                    md4VarArr[i2].a.c();
                    i2++;
                    is7VarArr2 = is7VarArr2;
                    z = false;
                    z2 = true;
                }
                am.g3(ms7Var.a0, (z6 || z5) ? 100L : 400L);
                break;
            case 10:
                is7[] is7VarArr3 = ms7Var.b;
                if (ms7Var.w0) {
                    ms7Var.w0 = false;
                    ms7Var.a2(is7VarArr3[0]);
                    ms7Var.a2(is7VarArr3[1]);
                    break;
                }
                break;
            case 11:
                ms7Var.p1();
                break;
            case 12:
                ms7Var.n0(false);
                break;
            case 13:
                if (ms7Var.q0) {
                    ms7Var.q0 = false;
                    ms7Var.p0 = false;
                    ms7Var.a2(ms7Var.b[0]);
                    break;
                }
                break;
            case 14:
                ms7Var.getClass();
                ms7Var.presentFragment(new lt7(new fj4((Object) ms7Var, (byte) 21)));
                break;
            case 15:
                ms7Var.m0(true);
                break;
            case 16:
                ms7Var.m0(false);
                break;
            case 17:
                is7[] is7VarArr4 = ms7Var.b;
                if (ms7Var.i0 != 0) {
                    ms7Var.i0 = (byte) 0;
                    ms7Var.a2(is7VarArr4[1]);
                    HashSet hashSet = ms7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(ms7Var.W1())) {
                            ms7Var.n0 = null;
                            break;
                        } else {
                            hs7 hs7Var = is7VarArr4[1].g;
                            if (hs7Var == null) {
                                ms7Var.n0 = null;
                                break;
                            } else {
                                hs7Var.animate().cancel();
                                hs7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(r63.g).withEndAction(new fk7(ms7Var, hs7Var, (byte) 11)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                ms7Var.I.setVisibility(8);
                break;
        }
    }
}
