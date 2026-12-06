// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr7 b;

    public /* synthetic */ rq7(rr7 rr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, mr7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        wn6 wn6Var;
        nr7[] nr7VarArr;
        sr7 ad;
        byte b = this.a;
        byte b2 = 8;
        boolean z = false;
        boolean z2 = true;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.v0();
                break;
            case 1:
                rr7Var.S = null;
                rr7Var.q1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                x9d x9dVar = launchActivity != null ? launchActivity.g1 : null;
                if ((x9dVar == null || x9dVar.c <= 0) && rr7Var.P != (i = rr7Var.Q)) {
                    rr7Var.P = i;
                    rr7Var.W1(false);
                    break;
                }
                break;
            case 3:
                rr7Var.b2();
                rr7Var.S1(0);
                rr7Var.Y1(0, true);
                rr7Var.A1(0);
                rr7Var.y1(0);
                break;
            case 4:
                rr7Var.b2();
                rr7Var.S1(1);
                rr7Var.Y1(1, true);
                rr7Var.A1(1);
                rr7Var.y1(1);
                break;
            case 5:
                rr7Var.P1();
                break;
            case 6:
                rr7Var.j1();
                break;
            case 7:
                rr7Var.getClass();
                rr7Var.showDialog(new tr8((e) rr7Var, 3, true));
                break;
            case 8:
                rr7Var.G0();
                break;
            case 9:
                nr7[] nr7VarArr2 = rr7Var.b;
                if (rr7Var.w0) {
                    rr7Var.w0 = false;
                    rr7Var.V1(nr7VarArr2[0]);
                    rr7Var.V1(nr7VarArr2[1]);
                    break;
                }
                break;
            case 10:
                rr7Var.l1();
                break;
            case 11:
                rr7Var.l0(false);
                break;
            case 12:
                nr7[] nr7VarArr3 = rr7Var.b;
                td4 td4Var = rr7Var.b0;
                jd4[] jd4VarArr = rr7Var.Z;
                if (rr7Var.getParentLayout() != null) {
                    wn6Var = null;
                    for (e eVar : rr7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof wn6) {
                            wn6Var = (wn6) eVar;
                        }
                    }
                } else {
                    wn6Var = null;
                }
                boolean z3 = wn6Var != null && wn6Var.c0() == rr7Var;
                boolean z4 = kd4.e(wn6Var) && !kd4.b(rr7Var);
                boolean z5 = z3 && z4;
                td4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), kd4.l(rr7Var));
                if (!z3 && rr7Var.d0) {
                    td4Var.b();
                }
                if (z3 && !rr7Var.d0) {
                    for (tr7 tr7Var : rr7Var.s0) {
                        if (tr7Var != null) {
                            tr7Var.h = false;
                        }
                    }
                }
                rr7Var.d0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < jd4VarArr.length) {
                    boolean z7 = (z4 && kd4.d(nr7VarArr3[i2].g)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        tr7 g0 = rr7Var.g0(i2);
                        ?? r12 = nr7VarArr3[i2].g;
                        if (g0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof vb4) && childAt.getHeight() > 0) {
                                    vb4 vb4Var = (vb4) childAt;
                                    boolean z8 = z2;
                                    if (!vb4Var.P) {
                                        nr7VarArr = nr7VarArr3;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = vb4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(g0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        nr7VarArr3 = nr7VarArr;
                                        z2 = true;
                                    }
                                }
                                nr7VarArr = nr7VarArr3;
                                nr7VarArr3 = nr7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    rr7Var.a2(i2);
                    jd4VarArr[i2].a.b(z7);
                    jd4VarArr[i2].a.c();
                    i2++;
                    nr7VarArr3 = nr7VarArr3;
                    z = false;
                    z2 = true;
                }
                ul.f3(rr7Var.a0, (z6 || z5) ? 100L : 400L);
                break;
            case 13:
                if (rr7Var.q0) {
                    rr7Var.q0 = false;
                    rr7Var.p0 = false;
                    rr7Var.V1(rr7Var.b[0]);
                    break;
                }
                break;
            case 14:
                rr7Var.getClass();
                rr7Var.presentFragment(new ss7(new xu4((Object) rr7Var, (byte) 16)));
                break;
            case 15:
                rr7Var.k0(true);
                break;
            case 16:
                rr7Var.k0(false);
                break;
            case 17:
                nr7[] nr7VarArr4 = rr7Var.b;
                if (rr7Var.i0 != 0) {
                    rr7Var.i0 = (byte) 0;
                    rr7Var.V1(nr7VarArr4[1]);
                    HashSet hashSet = rr7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(rr7Var.R1())) {
                            rr7Var.n0 = null;
                            break;
                        } else {
                            mr7 mr7Var = nr7VarArr4[1].g;
                            if (mr7Var == null) {
                                rr7Var.n0 = null;
                                break;
                            } else {
                                mr7Var.animate().cancel();
                                mr7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(n63.g).withEndAction(new sj7(rr7Var, mr7Var, b2)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                rr7Var.I.setVisibility(8);
                break;
        }
    }
}
