// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_viewSponsoredMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c18 b;

    public /* synthetic */ c08(c18 c18Var, byte b) {
        this.a = b;
        this.b = c18Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, x08] */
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
        sw6 sw6Var;
        boolean z;
        d18 ad;
        byte b = this.a;
        boolean z2 = false;
        boolean z3 = true;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.E0();
                break;
            case 1:
                c18Var.V = null;
                c18Var.y1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.O1;
                ppd ppdVar = launchActivity != null ? launchActivity.j1 : null;
                if ((ppdVar == null || ppdVar.c <= 0) && c18Var.S != (i = c18Var.T)) {
                    c18Var.S = i;
                    c18Var.h2(false);
                    break;
                }
                break;
            case 3:
                c18Var.m2();
                c18Var.d2(1);
                c18Var.j2(1, true);
                c18Var.J1(1);
                c18Var.H1(1);
                break;
            case 4:
                c18Var.a2();
                break;
            case 5:
                c18Var.r1();
                break;
            case 6:
                c18Var.getClass();
                c18Var.showDialog(new z19((e) c18Var, 3, true));
                break;
            case 7:
                c18Var.O0();
                break;
            case 8:
                y08[] y08VarArr = c18Var.b;
                if (c18Var.B0) {
                    c18Var.B0 = false;
                    c18Var.g2(y08VarArr[0]);
                    c18Var.g2(y08VarArr[1]);
                    break;
                }
                break;
            case 9:
                c18Var.t1();
                break;
            case 10:
                c18Var.s0(false);
                break;
            case 11:
                if (c18Var.v0) {
                    c18Var.v0 = false;
                    c18Var.u0 = false;
                    c18Var.g2(c18Var.b[0]);
                    break;
                }
                break;
            case 12:
                ej4 ej4Var = c18Var.e0;
                y08[] y08VarArr2 = c18Var.b;
                ti4[] ti4VarArr = c18Var.c0;
                if (c18Var.getParentLayout() != null) {
                    sw6Var = null;
                    for (e eVar : c18Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof sw6) {
                            sw6Var = (sw6) eVar;
                        }
                    }
                } else {
                    sw6Var = null;
                }
                boolean z4 = sw6Var != null && sw6Var.j0() == c18Var;
                boolean z5 = ui4.e(sw6Var) && !ui4.b(c18Var);
                boolean z6 = z4 && z5;
                ej4Var.c(z5, z6, PhotoViewer.D0() && PhotoViewer.r0().W0(), ui4.l(c18Var));
                if (!z4 && c18Var.g0) {
                    ej4Var.b();
                }
                if (z4 && !c18Var.g0) {
                    for (e18 e18Var : c18Var.x0) {
                        if (e18Var != null) {
                            e18Var.h = false;
                        }
                    }
                }
                c18Var.g0 = z4;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < ti4VarArr.length) {
                    boolean z8 = (z5 && ui4.d(y08VarArr2[i2].h)) ? z3 : z2;
                    z7 |= z8;
                    if (z8) {
                        e18 n0 = c18Var.n0(i2);
                        ?? r12 = y08VarArr2[i2].h;
                        if (n0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            boolean z9 = z2;
                            z = z9;
                            for (?? r15 = z9; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof gh4) && childAt.getHeight() > 0) {
                                    gh4 gh4Var = (gh4) childAt;
                                    boolean z10 = z3;
                                    if (!gh4Var.S && ((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = gh4Var.getAd()) != null && !ad.k) {
                                        ad.k = z10;
                                        TLMethod_messages_viewSponsoredMessage tLMethod_messages_viewSponsoredMessage = new TLMethod_messages_viewSponsoredMessage();
                                        tLMethod_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                        ConnectionsManager.getInstance(n0.a).sendRequest(tLMethod_messages_viewSponsoredMessage, null);
                                    }
                                }
                                z3 = true;
                            }
                            if (i2 != 0) {
                                boolean z11 = c18Var.j0;
                                if (z8) {
                                    if (!z11) {
                                        c18Var.j0 = true;
                                        c18Var.G1();
                                    }
                                    if (c18.X0(y08VarArr2[z])) {
                                        c18Var.i0 = System.currentTimeMillis();
                                    }
                                } else if (z11) {
                                    c18Var.j0 = z;
                                    c18Var.R1();
                                }
                            }
                            c18Var.l2(i2);
                            ti4VarArr[i2].a.b(z8);
                            ti4VarArr[i2].a.c();
                            i2++;
                            z2 = false;
                            z3 = true;
                        }
                    }
                    z = z2;
                    if (i2 != 0) {
                    }
                    c18Var.l2(i2);
                    ti4VarArr[i2].a.b(z8);
                    ti4VarArr[i2].a.c();
                    i2++;
                    z2 = false;
                    z3 = true;
                }
                cn.h3(c18Var.d0, (z7 || z6) ? 100L : 400L);
                break;
            case 13:
                c18Var.getClass();
                c18Var.presentFragment(new b28(new ei3(c18Var)));
                break;
            case 14:
                c18Var.r0(true);
                break;
            case 15:
                c18Var.r0(false);
                break;
            case 16:
                y08[] y08VarArr3 = c18Var.b;
                if (c18Var.n0 != 0) {
                    c18Var.n0 = (byte) 0;
                    c18Var.g2(y08VarArr3[1]);
                    HashSet hashSet = c18Var.s0;
                    if (hashSet != null) {
                        if (hashSet.equals(c18Var.c2())) {
                            c18Var.s0 = null;
                            break;
                        } else {
                            x08 x08Var = y08VarArr3[1].h;
                            if (x08Var == null) {
                                c18Var.s0 = null;
                                break;
                            } else {
                                x08Var.animate().cancel();
                                x08Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(m93.g).withEndAction(new ar7(c18Var, x08Var, (byte) 24)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                c18Var.L.setVisibility(8);
                break;
        }
    }
}
