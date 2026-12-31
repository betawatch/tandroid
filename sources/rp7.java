// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq7 b;

    public /* synthetic */ rp7(rq7 rq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, mq7] */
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
        hn6 hn6Var;
        nq7[] nq7VarArr;
        boolean z;
        nq7[] nq7VarArr2;
        sq7 ad;
        byte b = this.a;
        byte b2 = 26;
        boolean z2 = false;
        boolean z3 = true;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.D0();
                break;
            case 1:
                rq7Var.V = null;
                rq7Var.y1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.N1;
                oag oagVar = launchActivity != null ? launchActivity.j1 : null;
                if ((oagVar == null || oagVar.c <= 0) && rq7Var.S != (i = rq7Var.T)) {
                    rq7Var.S = i;
                    rq7Var.h2(false);
                    break;
                }
                break;
            case 3:
                rq7Var.m2();
                rq7Var.d2(1);
                rq7Var.j2(1, true);
                rq7Var.J1(1);
                rq7Var.H1(1);
                break;
            case 4:
                rq7Var.a2();
                break;
            case 5:
                rq7Var.r1();
                break;
            case 6:
                rq7Var.getClass();
                rq7Var.showDialog(new gq8((e) rq7Var, 3, true));
                break;
            case 7:
                rq7Var.O0();
                break;
            case 8:
                nq7[] nq7VarArr3 = rq7Var.b;
                if (rq7Var.C0) {
                    rq7Var.C0 = false;
                    rq7Var.g2(nq7VarArr3[0]);
                    rq7Var.g2(nq7VarArr3[1]);
                    break;
                }
                break;
            case 9:
                rq7Var.t1();
                break;
            case 10:
                rq7Var.s0(false);
                break;
            case 11:
                if (rq7Var.w0) {
                    rq7Var.w0 = false;
                    rq7Var.v0 = false;
                    rq7Var.g2(rq7Var.b[0]);
                    break;
                }
                break;
            case 12:
                cd4 cd4Var = rq7Var.e0;
                nq7[] nq7VarArr4 = rq7Var.b;
                mo6[] mo6VarArr = rq7Var.c0;
                if (rq7Var.getParentLayout() != null) {
                    hn6Var = null;
                    for (e eVar : rq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof hn6) {
                            hn6Var = (hn6) eVar;
                        }
                    }
                } else {
                    hn6Var = null;
                }
                boolean z4 = hn6Var != null && hn6Var.j0() == rq7Var;
                boolean z5 = sc4.e(hn6Var) && !sc4.b(rq7Var);
                boolean z6 = z4 && z5;
                cd4Var.c(z5, z6, PhotoViewer.B0() && PhotoViewer.q0().W0(), sc4.l(rq7Var));
                if (!z4 && rq7Var.g0) {
                    cd4Var.b();
                }
                if (z4 && !rq7Var.g0) {
                    for (joa joaVar : rq7Var.y0) {
                        if (joaVar != null) {
                            joaVar.g = false;
                        }
                    }
                }
                rq7Var.g0 = z4;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < mo6VarArr.length) {
                    boolean z8 = (z5 && sc4.d(nq7VarArr4[i2].h)) ? z3 : z2;
                    z7 |= z8;
                    if (z8) {
                        joa n0 = rq7Var.n0(i2);
                        ?? r12 = nq7VarArr4[i2].h;
                        if (n0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            boolean z9 = z2;
                            z = z9;
                            for (?? r15 = z9; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof gb4) && childAt.getHeight() > 0) {
                                    gb4 gb4Var = (gb4) childAt;
                                    boolean z10 = z3;
                                    if (!gb4Var.S) {
                                        nq7VarArr2 = nq7VarArr4;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = gb4Var.getAd()) != null && !ad.k) {
                                            ad.k = z10;
                                            kge kgeVar = new kge();
                                            kgeVar.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(n0.a).sendRequest(kgeVar, null);
                                        }
                                        z3 = true;
                                        nq7VarArr4 = nq7VarArr2;
                                    }
                                }
                                nq7VarArr2 = nq7VarArr4;
                                z3 = true;
                                nq7VarArr4 = nq7VarArr2;
                            }
                            nq7VarArr = nq7VarArr4;
                            if (i2 != 0) {
                                boolean z11 = rq7Var.j0;
                                if (z8) {
                                    if (!z11) {
                                        rq7Var.j0 = true;
                                        rq7Var.G1();
                                    }
                                    if (rq7.X0(nq7VarArr[z])) {
                                        rq7Var.i0 = System.currentTimeMillis();
                                    }
                                } else if (z11) {
                                    rq7Var.j0 = z;
                                    rq7Var.R1();
                                }
                            }
                            rq7Var.l2(i2);
                            ((ad4) mo6VarArr[i2].c).b(z8);
                            ((ad4) mo6VarArr[i2].c).c();
                            i2++;
                            nq7VarArr4 = nq7VarArr;
                            z2 = false;
                            z3 = true;
                        }
                    }
                    nq7VarArr = nq7VarArr4;
                    z = z2;
                    if (i2 != 0) {
                    }
                    rq7Var.l2(i2);
                    ((ad4) mo6VarArr[i2].c).b(z8);
                    ((ad4) mo6VarArr[i2].c).c();
                    i2++;
                    nq7VarArr4 = nq7VarArr;
                    z2 = false;
                    z3 = true;
                }
                pm.i3(rq7Var.d0, (z7 || z6) ? 100L : 400L);
                break;
            case 13:
                rq7Var.getClass();
                rq7Var.presentFragment(new pr7(new lh3(rq7Var, b2)));
                break;
            case 14:
                rq7Var.r0(true);
                break;
            case 15:
                rq7Var.r0(false);
                break;
            case 16:
                nq7[] nq7VarArr5 = rq7Var.b;
                if (rq7Var.n0 != 0) {
                    rq7Var.n0 = (byte) 0;
                    rq7Var.g2(nq7VarArr5[1]);
                    HashSet hashSet = rq7Var.s0;
                    if (hashSet != null) {
                        if (hashSet.equals(rq7Var.c2())) {
                            rq7Var.s0 = null;
                            break;
                        } else {
                            mq7 mq7Var = nq7VarArr5[1].h;
                            if (mq7Var == null) {
                                rq7Var.s0 = null;
                                break;
                            } else {
                                mq7Var.animate().cancel();
                                mq7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(t43.g).withEndAction(new zf7(rq7Var, mq7Var, b2)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                rq7Var.L.setVisibility(8);
                break;
        }
    }
}
