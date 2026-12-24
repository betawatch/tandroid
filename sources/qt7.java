// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_viewSponsoredMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su7 b;

    public /* synthetic */ qt7(su7 su7Var, byte b) {
        this.a = b;
        this.b = su7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, nu7] */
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
        qq6 qq6Var;
        boolean z;
        tu7 ad;
        byte b = this.a;
        boolean z2 = false;
        boolean z3 = true;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.x0();
                break;
            case 1:
                su7Var.S = null;
                su7Var.r1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.L1;
                yfd yfdVar = launchActivity != null ? launchActivity.g1 : null;
                if ((yfdVar == null || yfdVar.c <= 0) && su7Var.P != (i = su7Var.Q)) {
                    su7Var.P = i;
                    su7Var.a2(false);
                    break;
                }
                break;
            case 3:
                su7Var.f2();
                su7Var.W1(1);
                su7Var.c2(1, true);
                su7Var.C1(1);
                su7Var.A1(1);
                break;
            case 4:
                su7Var.T1();
                break;
            case 5:
                su7Var.k1();
                break;
            case 6:
                su7Var.getClass();
                su7Var.showDialog(new lv8((e) su7Var, 3, true));
                break;
            case 7:
                su7Var.H0();
                break;
            case 8:
                ou7[] ou7VarArr = su7Var.b;
                if (su7Var.y0) {
                    su7Var.y0 = false;
                    su7Var.Z1(ou7VarArr[0]);
                    su7Var.Z1(ou7VarArr[1]);
                    break;
                }
                break;
            case 9:
                su7Var.m1();
                break;
            case 10:
                su7Var.l0(false);
                break;
            case 11:
                if (su7Var.s0) {
                    su7Var.s0 = false;
                    su7Var.r0 = false;
                    su7Var.Z1(su7Var.b[0]);
                    break;
                }
                break;
            case 12:
                ke4 ke4Var = su7Var.b0;
                ou7[] ou7VarArr2 = su7Var.b;
                ae4[] ae4VarArr = su7Var.Z;
                if (su7Var.getParentLayout() != null) {
                    qq6Var = null;
                    for (e eVar : su7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof qq6) {
                            qq6Var = (qq6) eVar;
                        }
                    }
                } else {
                    qq6Var = null;
                }
                boolean z4 = qq6Var != null && qq6Var.c0() == su7Var;
                boolean z5 = be4.e(qq6Var) && !be4.b(su7Var);
                boolean z6 = z4 && z5;
                ke4Var.c(z5, z6, PhotoViewer.D0() && PhotoViewer.s0().W0(), be4.l(su7Var));
                if (!z4 && su7Var.d0) {
                    ke4Var.b();
                }
                if (z4 && !su7Var.d0) {
                    for (uu7 uu7Var : su7Var.u0) {
                        if (uu7Var != null) {
                            uu7Var.h = false;
                        }
                    }
                }
                su7Var.d0 = z4;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < ae4VarArr.length) {
                    boolean z8 = (z5 && be4.d(ou7VarArr2[i2].h)) ? z3 : z2;
                    z7 |= z8;
                    if (z8) {
                        uu7 g0 = su7Var.g0(i2);
                        ?? r12 = ou7VarArr2[i2].h;
                        if (g0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            boolean z9 = z2;
                            z = z9;
                            for (?? r15 = z9; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof mc4) && childAt.getHeight() > 0) {
                                    mc4 mc4Var = (mc4) childAt;
                                    boolean z10 = z3;
                                    if (!mc4Var.P && ((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = mc4Var.getAd()) != null && !ad.k) {
                                        ad.k = z10;
                                        TLMethod_messages_viewSponsoredMessage tLMethod_messages_viewSponsoredMessage = new TLMethod_messages_viewSponsoredMessage();
                                        tLMethod_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                        ConnectionsManager.getInstance(g0.a).sendRequest(tLMethod_messages_viewSponsoredMessage, null);
                                    }
                                }
                                z3 = true;
                            }
                            if (i2 != 0) {
                                boolean z11 = su7Var.g0;
                                if (z8) {
                                    if (!z11) {
                                        su7Var.g0 = true;
                                        su7Var.z1();
                                    }
                                    if (su7.Q0(ou7VarArr2[z])) {
                                        su7Var.f0 = System.currentTimeMillis();
                                    }
                                } else if (z11) {
                                    su7Var.g0 = z;
                                    su7Var.K1();
                                }
                            }
                            su7Var.e2(i2);
                            ae4VarArr[i2].a.b(z8);
                            ae4VarArr[i2].a.c();
                            i2++;
                            z2 = false;
                            z3 = true;
                        }
                    }
                    z = z2;
                    if (i2 != 0) {
                    }
                    su7Var.e2(i2);
                    ae4VarArr[i2].a.b(z8);
                    ae4VarArr[i2].a.c();
                    i2++;
                    z2 = false;
                    z3 = true;
                }
                bm.h3(su7Var.a0, (z7 || z6) ? 100L : 400L);
                break;
            case 13:
                su7Var.getClass();
                su7Var.presentFragment(new rv7(new gm3((Object) su7Var, (byte) 23)));
                break;
            case 14:
                su7Var.k0(true);
                break;
            case 15:
                su7Var.k0(false);
                break;
            case 16:
                ou7[] ou7VarArr3 = su7Var.b;
                if (su7Var.k0 != 0) {
                    su7Var.k0 = (byte) 0;
                    su7Var.Z1(ou7VarArr3[1]);
                    HashSet hashSet = su7Var.p0;
                    if (hashSet != null) {
                        if (hashSet.equals(su7Var.V1())) {
                            su7Var.p0 = null;
                            break;
                        } else {
                            nu7 nu7Var = ou7VarArr3[1].h;
                            if (nu7Var == null) {
                                su7Var.p0 = null;
                                break;
                            } else {
                                nu7Var.animate().cancel();
                                nu7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(a73.g).withEndAction(new im7(su7Var, nu7Var, (byte) 14)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                su7Var.I.setVisibility(8);
                break;
        }
    }
}
