// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k08 b;

    public /* synthetic */ kz7(k08 k08Var, byte b) {
        this.a = b;
        this.b = k08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, f08] */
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
        jw6 jw6Var;
        g08[] g08VarArr;
        boolean z;
        g08[] g08VarArr2;
        l08 ad;
        byte b = this.a;
        byte b2 = 23;
        boolean z2 = false;
        boolean z3 = true;
        k08 k08Var = this.b;
        switch (b) {
            case 0:
                k08Var.E0();
                break;
            case 1:
                k08Var.V = null;
                k08Var.y1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.N1;
                f7f f7fVar = launchActivity != null ? launchActivity.j1 : null;
                if ((f7fVar == null || f7fVar.c <= 0) && k08Var.S != (i = k08Var.T)) {
                    k08Var.S = i;
                    k08Var.h2(false);
                    break;
                }
                break;
            case 3:
                k08Var.m2();
                k08Var.d2(1);
                k08Var.j2(1, true);
                k08Var.J1(1);
                k08Var.H1(1);
                break;
            case 4:
                k08Var.a2();
                break;
            case 5:
                k08Var.r1();
                break;
            case 6:
                k08Var.getClass();
                k08Var.showDialog(new w09((e) k08Var, 3, true));
                break;
            case 7:
                k08Var.O0();
                break;
            case 8:
                g08[] g08VarArr3 = k08Var.b;
                if (k08Var.C0) {
                    k08Var.C0 = false;
                    k08Var.g2(g08VarArr3[0]);
                    k08Var.g2(g08VarArr3[1]);
                    break;
                }
                break;
            case 9:
                k08Var.t1();
                break;
            case 10:
                k08Var.t0(false);
                break;
            case 11:
                if (k08Var.w0) {
                    k08Var.w0 = false;
                    k08Var.v0 = false;
                    k08Var.g2(k08Var.b[0]);
                    break;
                }
                break;
            case 12:
                wi4 wi4Var = k08Var.e0;
                g08[] g08VarArr4 = k08Var.b;
                li4[] li4VarArr = k08Var.c0;
                if (k08Var.getParentLayout() != null) {
                    jw6Var = null;
                    for (e eVar : k08Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof jw6) {
                            jw6Var = (jw6) eVar;
                        }
                    }
                } else {
                    jw6Var = null;
                }
                boolean z4 = jw6Var != null && jw6Var.k0() == k08Var;
                boolean z5 = mi4.e(jw6Var) && !mi4.b(k08Var);
                boolean z6 = z4 && z5;
                wi4Var.c(z5, z6, PhotoViewer.D0() && PhotoViewer.s0().W0(), mi4.l(k08Var));
                if (!z4 && k08Var.g0) {
                    wi4Var.b();
                }
                if (z4 && !k08Var.g0) {
                    for (m08 m08Var : k08Var.y0) {
                        if (m08Var != null) {
                            m08Var.h = false;
                        }
                    }
                }
                k08Var.g0 = z4;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < li4VarArr.length) {
                    boolean z8 = (z5 && mi4.d(g08VarArr4[i2].h)) ? z3 : z2;
                    z7 |= z8;
                    if (z8) {
                        m08 o0 = k08Var.o0(i2);
                        ?? r12 = g08VarArr4[i2].h;
                        if (o0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            boolean z9 = z2;
                            z = z9;
                            for (?? r15 = z9; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof yg4) && childAt.getHeight() > 0) {
                                    yg4 yg4Var = (yg4) childAt;
                                    boolean z10 = z3;
                                    if (!yg4Var.S) {
                                        g08VarArr2 = g08VarArr4;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = yg4Var.getAd()) != null && !ad.k) {
                                            ad.k = z10;
                                            ebd ebdVar = new ebd();
                                            ebdVar.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(o0.a).sendRequest(ebdVar, null);
                                        }
                                        z3 = true;
                                        g08VarArr4 = g08VarArr2;
                                    }
                                }
                                g08VarArr2 = g08VarArr4;
                                z3 = true;
                                g08VarArr4 = g08VarArr2;
                            }
                            g08VarArr = g08VarArr4;
                            if (i2 != 0) {
                                boolean z11 = k08Var.j0;
                                if (z8) {
                                    if (!z11) {
                                        k08Var.j0 = true;
                                        k08Var.G1();
                                    }
                                    if (k08.X0(g08VarArr[z])) {
                                        k08Var.i0 = System.currentTimeMillis();
                                    }
                                } else if (z11) {
                                    k08Var.j0 = z;
                                    k08Var.R1();
                                }
                            }
                            k08Var.l2(i2);
                            li4VarArr[i2].a.b(z8);
                            li4VarArr[i2].a.c();
                            i2++;
                            g08VarArr4 = g08VarArr;
                            z2 = false;
                            z3 = true;
                        }
                    }
                    g08VarArr = g08VarArr4;
                    z = z2;
                    if (i2 != 0) {
                    }
                    k08Var.l2(i2);
                    li4VarArr[i2].a.b(z8);
                    li4VarArr[i2].a.c();
                    i2++;
                    g08VarArr4 = g08VarArr;
                    z2 = false;
                    z3 = true;
                }
                an.i3(k08Var.d0, (z7 || z6) ? 100L : 400L);
                break;
            case 13:
                k08Var.getClass();
                k08Var.presentFragment(new i18(new al3(k08Var, b2)));
                break;
            case 14:
                k08Var.s0(true);
                break;
            case 15:
                k08Var.s0(false);
                break;
            case 16:
                g08[] g08VarArr5 = k08Var.b;
                if (k08Var.n0 != 0) {
                    k08Var.n0 = (byte) 0;
                    k08Var.g2(g08VarArr5[1]);
                    HashSet hashSet = k08Var.s0;
                    if (hashSet != null) {
                        if (hashSet.equals(k08Var.c2())) {
                            k08Var.s0 = null;
                            break;
                        } else {
                            f08 f08Var = g08VarArr5[1].h;
                            if (f08Var == null) {
                                k08Var.s0 = null;
                                break;
                            } else {
                                f08Var.animate().cancel();
                                f08Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(c93.g).withEndAction(new qq7(k08Var, f08Var, b2)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                k08Var.L.setVisibility(8);
                break;
        }
    }
}
