// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz7 b;

    public /* synthetic */ qy7(pz7 pz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, kz7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        iv6 iv6Var;
        lz7[] lz7VarArr;
        qz7 ad;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.F0();
                break;
            case 1:
                pz7Var.V = null;
                pz7Var.A1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.L1;
                and andVar = launchActivity != null ? launchActivity.j1 : null;
                if ((andVar == null || andVar.c <= 0) && pz7Var.S != (i = pz7Var.T)) {
                    pz7Var.S = i;
                    pz7Var.h2(false);
                    break;
                }
                break;
            case 3:
                pz7Var.a2();
                break;
            case 4:
                pz7Var.t1();
                break;
            case 5:
                pz7Var.m2();
                pz7Var.d2(0);
                pz7Var.j2(0, true);
                pz7Var.L1(0);
                pz7Var.J1(0);
                break;
            case 6:
                pz7Var.m2();
                pz7Var.d2(1);
                pz7Var.j2(1, true);
                pz7Var.L1(1);
                pz7Var.J1(1);
                break;
            case 7:
                pz7Var.getClass();
                pz7Var.showDialog(new m09((e) pz7Var, 3, true));
                break;
            case 8:
                pz7Var.R0();
                break;
            case 9:
                lz7[] lz7VarArr2 = pz7Var.b;
                ai4 ai4Var = pz7Var.e0;
                ph4[] ph4VarArr = pz7Var.c0;
                if (pz7Var.getParentLayout() != null) {
                    iv6Var = null;
                    for (e eVar : pz7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof iv6) {
                            iv6Var = (iv6) eVar;
                        }
                    }
                } else {
                    iv6Var = null;
                }
                boolean z3 = iv6Var != null && iv6Var.j0() == pz7Var;
                boolean z4 = qh4.e(iv6Var) && !qh4.b(pz7Var);
                boolean z5 = z3 && z4;
                ai4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.q0().V0(), qh4.l(pz7Var));
                if (!z3 && pz7Var.g0) {
                    ai4Var.b();
                }
                if (z3 && !pz7Var.g0) {
                    for (rz7 rz7Var : pz7Var.v0) {
                        if (rz7Var != null) {
                            rz7Var.h = false;
                        }
                    }
                }
                pz7Var.g0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < ph4VarArr.length) {
                    boolean z7 = (z4 && qh4.d(lz7VarArr2[i2].g)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        rz7 n0 = pz7Var.n0(i2);
                        ?? r12 = lz7VarArr2[i2].g;
                        if (n0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof cg4) && childAt.getHeight() > 0) {
                                    cg4 cg4Var = (cg4) childAt;
                                    boolean z8 = z2;
                                    if (!cg4Var.S) {
                                        lz7VarArr = lz7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = cg4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(n0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        lz7VarArr2 = lz7VarArr;
                                        z2 = true;
                                    }
                                }
                                lz7VarArr = lz7VarArr2;
                                lz7VarArr2 = lz7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    pz7Var.l2(i2);
                    ph4VarArr[i2].a.b(z7);
                    ph4VarArr[i2].a.c();
                    i2++;
                    lz7VarArr2 = lz7VarArr2;
                    z = false;
                    z2 = true;
                }
                cm.g3(pz7Var.d0, (z6 || z5) ? 100L : 400L);
                break;
            case 10:
                lz7[] lz7VarArr3 = pz7Var.b;
                if (pz7Var.z0) {
                    pz7Var.z0 = false;
                    pz7Var.g2(lz7VarArr3[0]);
                    pz7Var.g2(lz7VarArr3[1]);
                    break;
                }
                break;
            case 11:
                pz7Var.v1();
                break;
            case 12:
                pz7Var.t0(false);
                break;
            case 13:
                if (pz7Var.t0) {
                    pz7Var.t0 = false;
                    pz7Var.s0 = false;
                    pz7Var.g2(pz7Var.b[0]);
                    break;
                }
                break;
            case 14:
                pz7Var.getClass();
                pz7Var.presentFragment(new o08(new ah3(pz7Var)));
                break;
            case 15:
                pz7Var.s0(true);
                break;
            case 16:
                pz7Var.s0(false);
                break;
            case 17:
                lz7[] lz7VarArr4 = pz7Var.b;
                if (pz7Var.l0 != 0) {
                    pz7Var.l0 = (byte) 0;
                    pz7Var.g2(lz7VarArr4[1]);
                    HashSet hashSet = pz7Var.q0;
                    if (hashSet != null) {
                        if (hashSet.equals(pz7Var.c2())) {
                            pz7Var.q0 = null;
                            break;
                        } else {
                            kz7 kz7Var = lz7VarArr4[1].g;
                            if (kz7Var == null) {
                                pz7Var.q0 = null;
                                break;
                            } else {
                                kz7Var.animate().cancel();
                                kz7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(i83.g).withEndAction(new dq7(pz7Var, kz7Var, (byte) 21)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                pz7Var.L.setVisibility(8);
                break;
        }
    }
}
