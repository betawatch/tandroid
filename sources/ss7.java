// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st7 b;

    public /* synthetic */ ss7(st7 st7Var, byte b) {
        this.a = b;
        this.b = st7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, nt7] */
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
        dq6 dq6Var;
        ot7[] ot7VarArr;
        boolean z;
        ot7[] ot7VarArr2;
        tt7 ad;
        byte b = this.a;
        byte b2 = 2;
        boolean z2 = false;
        boolean z3 = true;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.E0();
                break;
            case 1:
                st7Var.V = null;
                st7Var.y1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.N1;
                ezf ezfVar = launchActivity != null ? launchActivity.j1 : null;
                if ((ezfVar == null || ezfVar.c <= 0) && st7Var.S != (i = st7Var.T)) {
                    st7Var.S = i;
                    st7Var.h2(false);
                    break;
                }
                break;
            case 3:
                st7Var.m2();
                st7Var.d2(1);
                st7Var.j2(1, true);
                st7Var.J1(1);
                st7Var.H1(1);
                break;
            case 4:
                st7Var.a2();
                break;
            case 5:
                st7Var.r1();
                break;
            case 6:
                st7Var.getClass();
                st7Var.showDialog(new lt8((e) st7Var, 3, true));
                break;
            case 7:
                st7Var.O0();
                break;
            case 8:
                ot7[] ot7VarArr3 = st7Var.b;
                if (st7Var.C0) {
                    st7Var.C0 = false;
                    st7Var.g2(ot7VarArr3[0]);
                    st7Var.g2(ot7VarArr3[1]);
                    break;
                }
                break;
            case 9:
                st7Var.t1();
                break;
            case 10:
                st7Var.t0(false);
                break;
            case 11:
                if (st7Var.w0) {
                    st7Var.w0 = false;
                    st7Var.v0 = false;
                    st7Var.g2(st7Var.b[0]);
                    break;
                }
                break;
            case 12:
                ef4 ef4Var = st7Var.e0;
                ot7[] ot7VarArr4 = st7Var.b;
                te4[] te4VarArr = st7Var.c0;
                if (st7Var.getParentLayout() != null) {
                    dq6Var = null;
                    for (e eVar : st7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof dq6) {
                            dq6Var = (dq6) eVar;
                        }
                    }
                } else {
                    dq6Var = null;
                }
                boolean z4 = dq6Var != null && dq6Var.k0() == st7Var;
                boolean z5 = ue4.e(dq6Var) && !ue4.b(st7Var);
                boolean z6 = z4 && z5;
                ef4Var.c(z5, z6, PhotoViewer.D0() && PhotoViewer.s0().W0(), ue4.l(st7Var));
                if (!z4 && st7Var.g0) {
                    ef4Var.b();
                }
                if (z4 && !st7Var.g0) {
                    for (ut7 ut7Var : st7Var.y0) {
                        if (ut7Var != null) {
                            ut7Var.h = false;
                        }
                    }
                }
                st7Var.g0 = z4;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < te4VarArr.length) {
                    boolean z8 = (z5 && ue4.d(ot7VarArr4[i2].h)) ? z3 : z2;
                    z7 |= z8;
                    if (z8) {
                        ut7 o0 = st7Var.o0(i2);
                        ?? r12 = ot7VarArr4[i2].h;
                        if (o0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            boolean z9 = z2;
                            z = z9;
                            for (?? r15 = z9; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof gd4) && childAt.getHeight() > 0) {
                                    gd4 gd4Var = (gd4) childAt;
                                    boolean z10 = z3;
                                    if (!gd4Var.S) {
                                        ot7VarArr2 = ot7VarArr4;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = gd4Var.getAd()) != null && !ad.k) {
                                            ad.k = z10;
                                            m4e m4eVar = new m4e();
                                            m4eVar.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(o0.a).sendRequest(m4eVar, null);
                                        }
                                        z3 = true;
                                        ot7VarArr4 = ot7VarArr2;
                                    }
                                }
                                ot7VarArr2 = ot7VarArr4;
                                z3 = true;
                                ot7VarArr4 = ot7VarArr2;
                            }
                            ot7VarArr = ot7VarArr4;
                            if (i2 != 0) {
                                boolean z11 = st7Var.j0;
                                if (z8) {
                                    if (!z11) {
                                        st7Var.j0 = true;
                                        st7Var.G1();
                                    }
                                    if (st7.X0(ot7VarArr[z])) {
                                        st7Var.i0 = System.currentTimeMillis();
                                    }
                                } else if (z11) {
                                    st7Var.j0 = z;
                                    st7Var.R1();
                                }
                            }
                            st7Var.l2(i2);
                            te4VarArr[i2].a.b(z8);
                            te4VarArr[i2].a.c();
                            i2++;
                            ot7VarArr4 = ot7VarArr;
                            z2 = false;
                            z3 = true;
                        }
                    }
                    ot7VarArr = ot7VarArr4;
                    z = z2;
                    if (i2 != 0) {
                    }
                    st7Var.l2(i2);
                    te4VarArr[i2].a.b(z8);
                    te4VarArr[i2].a.c();
                    i2++;
                    ot7VarArr4 = ot7VarArr;
                    z2 = false;
                    z3 = true;
                }
                nm.i3(st7Var.d0, (z7 || z6) ? 100L : 400L);
                break;
            case 13:
                st7Var.getClass();
                st7Var.presentFragment(new qu7(new p77(st7Var, b2)));
                break;
            case 14:
                st7Var.s0(true);
                break;
            case 15:
                st7Var.s0(false);
                break;
            case 16:
                ot7[] ot7VarArr5 = st7Var.b;
                if (st7Var.n0 != 0) {
                    st7Var.n0 = (byte) 0;
                    st7Var.g2(ot7VarArr5[1]);
                    HashSet hashSet = st7Var.s0;
                    if (hashSet != null) {
                        if (hashSet.equals(st7Var.c2())) {
                            st7Var.s0 = null;
                            break;
                        } else {
                            nt7 nt7Var = ot7VarArr5[1].h;
                            if (nt7Var == null) {
                                st7Var.s0 = null;
                                break;
                            } else {
                                nt7Var.animate().cancel();
                                nt7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(h63.g).withEndAction(new yj7(st7Var, nt7Var, (byte) 23)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                st7Var.L.setVisibility(8);
                break;
        }
    }
}
