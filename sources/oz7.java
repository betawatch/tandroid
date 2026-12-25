// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_viewSponsoredMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o08 b;

    public /* synthetic */ oz7(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, j08] */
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
        pw6 pw6Var;
        boolean z;
        p08 ad;
        byte b = this.a;
        boolean z2 = false;
        boolean z3 = true;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.E0();
                break;
            case 1:
                o08Var.V = null;
                o08Var.y1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.N1;
                fod fodVar = launchActivity != null ? launchActivity.j1 : null;
                if ((fodVar == null || fodVar.c <= 0) && o08Var.S != (i = o08Var.T)) {
                    o08Var.S = i;
                    o08Var.h2(false);
                    break;
                }
                break;
            case 3:
                o08Var.m2();
                o08Var.d2(1);
                o08Var.j2(1, true);
                o08Var.J1(1);
                o08Var.H1(1);
                break;
            case 4:
                o08Var.a2();
                break;
            case 5:
                o08Var.r1();
                break;
            case 6:
                o08Var.getClass();
                o08Var.showDialog(new a19((e) o08Var, 3, true));
                break;
            case 7:
                o08Var.O0();
                break;
            case 8:
                k08[] k08VarArr = o08Var.b;
                if (o08Var.B0) {
                    o08Var.B0 = false;
                    o08Var.g2(k08VarArr[0]);
                    o08Var.g2(k08VarArr[1]);
                    break;
                }
                break;
            case 9:
                o08Var.t1();
                break;
            case 10:
                o08Var.s0(false);
                break;
            case 11:
                if (o08Var.v0) {
                    o08Var.v0 = false;
                    o08Var.u0 = false;
                    o08Var.g2(o08Var.b[0]);
                    break;
                }
                break;
            case 12:
                cj4 cj4Var = o08Var.e0;
                k08[] k08VarArr2 = o08Var.b;
                ri4[] ri4VarArr = o08Var.c0;
                if (o08Var.getParentLayout() != null) {
                    pw6Var = null;
                    for (e eVar : o08Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof pw6) {
                            pw6Var = (pw6) eVar;
                        }
                    }
                } else {
                    pw6Var = null;
                }
                boolean z4 = pw6Var != null && pw6Var.j0() == o08Var;
                boolean z5 = si4.e(pw6Var) && !si4.b(o08Var);
                boolean z6 = z4 && z5;
                cj4Var.c(z5, z6, PhotoViewer.D0() && PhotoViewer.r0().W0(), si4.l(o08Var));
                if (!z4 && o08Var.g0) {
                    cj4Var.b();
                }
                if (z4 && !o08Var.g0) {
                    for (q08 q08Var : o08Var.x0) {
                        if (q08Var != null) {
                            q08Var.h = false;
                        }
                    }
                }
                o08Var.g0 = z4;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < ri4VarArr.length) {
                    boolean z8 = (z5 && si4.d(k08VarArr2[i2].h)) ? z3 : z2;
                    z7 |= z8;
                    if (z8) {
                        q08 n0 = o08Var.n0(i2);
                        ?? r12 = k08VarArr2[i2].h;
                        if (n0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            boolean z9 = z2;
                            z = z9;
                            for (?? r15 = z9; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof eh4) && childAt.getHeight() > 0) {
                                    eh4 eh4Var = (eh4) childAt;
                                    boolean z10 = z3;
                                    if (!eh4Var.S && ((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = eh4Var.getAd()) != null && !ad.k) {
                                        ad.k = z10;
                                        TLMethod_messages_viewSponsoredMessage tLMethod_messages_viewSponsoredMessage = new TLMethod_messages_viewSponsoredMessage();
                                        tLMethod_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                        ConnectionsManager.getInstance(n0.a).sendRequest(tLMethod_messages_viewSponsoredMessage, null);
                                    }
                                }
                                z3 = true;
                            }
                            if (i2 != 0) {
                                boolean z11 = o08Var.j0;
                                if (z8) {
                                    if (!z11) {
                                        o08Var.j0 = true;
                                        o08Var.G1();
                                    }
                                    if (o08.X0(k08VarArr2[z])) {
                                        o08Var.i0 = System.currentTimeMillis();
                                    }
                                } else if (z11) {
                                    o08Var.j0 = z;
                                    o08Var.R1();
                                }
                            }
                            o08Var.l2(i2);
                            ri4VarArr[i2].a.b(z8);
                            ri4VarArr[i2].a.c();
                            i2++;
                            z2 = false;
                            z3 = true;
                        }
                    }
                    z = z2;
                    if (i2 != 0) {
                    }
                    o08Var.l2(i2);
                    ri4VarArr[i2].a.b(z8);
                    ri4VarArr[i2].a.c();
                    i2++;
                    z2 = false;
                    z3 = true;
                }
                cn.h3(o08Var.d0, (z7 || z6) ? 100L : 400L);
                break;
            case 13:
                o08Var.getClass();
                o08Var.presentFragment(new n18(new ci3(o08Var)));
                break;
            case 14:
                o08Var.r0(true);
                break;
            case 15:
                o08Var.r0(false);
                break;
            case 16:
                k08[] k08VarArr3 = o08Var.b;
                if (o08Var.n0 != 0) {
                    o08Var.n0 = (byte) 0;
                    o08Var.g2(k08VarArr3[1]);
                    HashSet hashSet = o08Var.s0;
                    if (hashSet != null) {
                        if (hashSet.equals(o08Var.c2())) {
                            o08Var.s0 = null;
                            break;
                        } else {
                            j08 j08Var = k08VarArr3[1].h;
                            if (j08Var == null) {
                                o08Var.s0 = null;
                                break;
                            } else {
                                j08Var.animate().cancel();
                                j08Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(k93.g).withEndAction(new wq7(o08Var, j08Var, (byte) 23)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                o08Var.L.setVisibility(8);
                break;
        }
    }
}
