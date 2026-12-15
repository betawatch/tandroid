// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt7 b;

    public /* synthetic */ is7(jt7 jt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, et7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        wp6 wp6Var;
        ft7[] ft7VarArr;
        kt7 ad;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.y0();
                break;
            case 1:
                jt7Var.S = null;
                jt7Var.t1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                ccd ccdVar = launchActivity != null ? launchActivity.g1 : null;
                if ((ccdVar == null || ccdVar.c <= 0) && jt7Var.P != (i = jt7Var.Q)) {
                    jt7Var.P = i;
                    jt7Var.a2(false);
                    break;
                }
                break;
            case 3:
                jt7Var.T1();
                break;
            case 4:
                jt7Var.m1();
                break;
            case 5:
                jt7Var.f2();
                jt7Var.W1(0);
                jt7Var.c2(0, true);
                jt7Var.E1(0);
                jt7Var.C1(0);
                break;
            case 6:
                jt7Var.f2();
                jt7Var.W1(1);
                jt7Var.c2(1, true);
                jt7Var.E1(1);
                jt7Var.C1(1);
                break;
            case 7:
                jt7Var.getClass();
                jt7Var.showDialog(new ot8((e) jt7Var, 3, true));
                break;
            case 8:
                jt7Var.K0();
                break;
            case 9:
                ft7[] ft7VarArr2 = jt7Var.b;
                ke4 ke4Var = jt7Var.b0;
                ae4[] ae4VarArr = jt7Var.Z;
                if (jt7Var.getParentLayout() != null) {
                    wp6Var = null;
                    for (e eVar : jt7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof wp6) {
                            wp6Var = (wp6) eVar;
                        }
                    }
                } else {
                    wp6Var = null;
                }
                boolean z3 = wp6Var != null && wp6Var.d0() == jt7Var;
                boolean z4 = be4.e(wp6Var) && !be4.b(jt7Var);
                boolean z5 = z3 && z4;
                ke4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), be4.l(jt7Var));
                if (!z3 && jt7Var.d0) {
                    ke4Var.b();
                }
                if (z3 && !jt7Var.d0) {
                    for (lt7 lt7Var : jt7Var.s0) {
                        if (lt7Var != null) {
                            lt7Var.h = false;
                        }
                    }
                }
                jt7Var.d0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < ae4VarArr.length) {
                    boolean z7 = (z4 && be4.d(ft7VarArr2[i2].g)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        lt7 h0 = jt7Var.h0(i2);
                        ?? r12 = ft7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof mc4) && childAt.getHeight() > 0) {
                                    mc4 mc4Var = (mc4) childAt;
                                    boolean z8 = z2;
                                    if (!mc4Var.P) {
                                        ft7VarArr = ft7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = mc4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        ft7VarArr2 = ft7VarArr;
                                        z2 = true;
                                    }
                                }
                                ft7VarArr = ft7VarArr2;
                                ft7VarArr2 = ft7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    jt7Var.e2(i2);
                    ae4VarArr[i2].a.b(z7);
                    ae4VarArr[i2].a.c();
                    i2++;
                    ft7VarArr2 = ft7VarArr2;
                    z = false;
                    z2 = true;
                }
                bm.g3(jt7Var.a0, (z6 || z5) ? 100L : 400L);
                break;
            case 10:
                ft7[] ft7VarArr3 = jt7Var.b;
                if (jt7Var.w0) {
                    jt7Var.w0 = false;
                    jt7Var.Z1(ft7VarArr3[0]);
                    jt7Var.Z1(ft7VarArr3[1]);
                    break;
                }
                break;
            case 11:
                jt7Var.o1();
                break;
            case 12:
                jt7Var.n0(false);
                break;
            case 13:
                if (jt7Var.q0) {
                    jt7Var.q0 = false;
                    jt7Var.p0 = false;
                    jt7Var.Z1(jt7Var.b[0]);
                    break;
                }
                break;
            case 14:
                jt7Var.getClass();
                jt7Var.presentFragment(new iu7(new vl4((Object) jt7Var, (byte) 20)));
                break;
            case 15:
                jt7Var.m0(true);
                break;
            case 16:
                jt7Var.m0(false);
                break;
            case 17:
                ft7[] ft7VarArr4 = jt7Var.b;
                if (jt7Var.i0 != 0) {
                    jt7Var.i0 = (byte) 0;
                    jt7Var.Z1(ft7VarArr4[1]);
                    HashSet hashSet = jt7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(jt7Var.V1())) {
                            jt7Var.n0 = null;
                            break;
                        } else {
                            et7 et7Var = ft7VarArr4[1].g;
                            if (et7Var == null) {
                                jt7Var.n0 = null;
                                break;
                            } else {
                                et7Var.animate().cancel();
                                et7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(f73.g).withEndAction(new cl7(jt7Var, et7Var, (byte) 10)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                jt7Var.I.setVisibility(8);
                break;
        }
    }
}
