// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class en7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo7 b;

    public /* synthetic */ en7(eo7 eo7Var, byte b) {
        this.a = b;
        this.b = eo7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, zn7] */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        dl6 dl6Var;
        boolean z;
        fo7 ad;
        byte b = this.a;
        boolean z2 = false;
        boolean z3 = true;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                eo7Var.E0();
                break;
            case 1:
                eo7Var.V = null;
                eo7Var.y1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.N1;
                jag jagVar = launchActivity != null ? launchActivity.j1 : null;
                if ((jagVar == null || jagVar.c <= 0) && eo7Var.S != (i = eo7Var.T)) {
                    eo7Var.S = i;
                    eo7Var.h2(false);
                    break;
                }
                break;
            case 3:
                eo7Var.m2();
                eo7Var.d2(1);
                eo7Var.j2(1, true);
                eo7Var.J1(1);
                eo7Var.H1(1);
                break;
            case 4:
                eo7Var.a2();
                break;
            case 5:
                eo7Var.r1();
                break;
            case 6:
                eo7Var.getClass();
                eo7Var.showDialog(new gn8((e) eo7Var, 3, true));
                break;
            case 7:
                eo7Var.O0();
                break;
            case 8:
                ao7[] ao7VarArr = eo7Var.b;
                if (eo7Var.C0) {
                    eo7Var.C0 = false;
                    eo7Var.g2(ao7VarArr[0]);
                    eo7Var.g2(ao7VarArr[1]);
                    break;
                }
                break;
            case 9:
                eo7Var.t1();
                break;
            case 10:
                eo7Var.t0(false);
                break;
            case 11:
                if (eo7Var.w0) {
                    eo7Var.w0 = false;
                    eo7Var.v0 = false;
                    eo7Var.g2(eo7Var.b[0]);
                    break;
                }
                break;
            case 12:
                jb4 jb4Var = eo7Var.e0;
                ao7[] ao7VarArr2 = eo7Var.b;
                hm6[] hm6VarArr = eo7Var.c0;
                if (eo7Var.getParentLayout() != null) {
                    dl6Var = null;
                    for (e eVar : eo7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof dl6) {
                            dl6Var = (dl6) eVar;
                        }
                    }
                } else {
                    dl6Var = null;
                }
                boolean z4 = dl6Var != null && dl6Var.u0() == eo7Var;
                boolean z5 = ab4.e(dl6Var) && !ab4.b(eo7Var);
                boolean z6 = z4 && z5;
                jb4Var.c(z5, z6, PhotoViewer.D0() && PhotoViewer.s0().W0(), ab4.l(eo7Var));
                if (!z4 && eo7Var.g0) {
                    jb4Var.b();
                }
                if (z4 && !eo7Var.g0) {
                    for (nja njaVar : eo7Var.y0) {
                        if (njaVar != null) {
                            njaVar.g = false;
                        }
                    }
                }
                eo7Var.g0 = z4;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < hm6VarArr.length) {
                    boolean z8 = (z5 && ab4.d(ao7VarArr2[i2].h)) ? z3 : z2;
                    z7 |= z8;
                    if (z8) {
                        nja m0 = eo7Var.m0(i2);
                        ?? r12 = ao7VarArr2[i2].h;
                        if (m0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            boolean z9 = z2;
                            z = z9;
                            for (?? r15 = z9; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof o94) && childAt.getHeight() > 0) {
                                    o94 o94Var = (o94) childAt;
                                    boolean z10 = z3;
                                    if (!o94Var.S && ((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = o94Var.getAd()) != null && !ad.k) {
                                        ad.k = z10;
                                        sge sgeVar = new sge();
                                        sgeVar.random_id = ad.b.random_id;
                                        ConnectionsManager.getInstance(m0.a).sendRequest(sgeVar, null);
                                    }
                                }
                                z3 = true;
                            }
                            if (i2 != 0) {
                                boolean z11 = eo7Var.j0;
                                if (z8) {
                                    if (!z11) {
                                        eo7Var.j0 = true;
                                        eo7Var.G1();
                                    }
                                    if (eo7.X0(ao7VarArr2[z])) {
                                        eo7Var.i0 = System.currentTimeMillis();
                                    }
                                } else if (z11) {
                                    eo7Var.j0 = z;
                                    eo7Var.R1();
                                }
                            }
                            eo7Var.l2(i2);
                            ((hb4) hm6VarArr[i2].c).b(z8);
                            ((hb4) hm6VarArr[i2].c).c();
                            i2++;
                            z2 = false;
                            z3 = true;
                        }
                    }
                    z = z2;
                    if (i2 != 0) {
                    }
                    eo7Var.l2(i2);
                    ((hb4) hm6VarArr[i2].c).b(z8);
                    ((hb4) hm6VarArr[i2].c).c();
                    i2++;
                    z2 = false;
                    z3 = true;
                }
                pm.i3(eo7Var.d0, (z7 || z6) ? 100L : 400L);
                break;
            case 13:
                eo7Var.getClass();
                eo7Var.presentFragment(new cp7(new se3((Object) eo7Var, (byte) 28)));
                break;
            case 14:
                eo7Var.s0(true);
                break;
            case 15:
                eo7Var.s0(false);
                break;
            case 16:
                ao7[] ao7VarArr3 = eo7Var.b;
                if (eo7Var.n0 != 0) {
                    eo7Var.n0 = (byte) 0;
                    eo7Var.g2(ao7VarArr3[1]);
                    HashSet hashSet = eo7Var.s0;
                    if (hashSet != null) {
                        if (hashSet.equals(eo7Var.c2())) {
                            eo7Var.s0 = null;
                            break;
                        } else {
                            zn7 zn7Var = ao7VarArr3[1].h;
                            if (zn7Var == null) {
                                eo7Var.s0 = null;
                                break;
                            } else {
                                zn7Var.animate().cancel();
                                zn7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(q33.g).withEndAction(new kd7(eo7Var, zn7Var, (byte) 26)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                eo7Var.L.setVisibility(8);
                break;
        }
    }
}
