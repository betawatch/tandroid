// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr7 b;

    public /* synthetic */ lq7(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, gr7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        qn6 qn6Var;
        hr7[] hr7VarArr;
        mr7 ad;
        byte b = this.a;
        byte b2 = 8;
        boolean z = false;
        boolean z2 = true;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.v0();
                break;
            case 1:
                lr7Var.S = null;
                lr7Var.n1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                r9d r9dVar = launchActivity != null ? launchActivity.g1 : null;
                if ((r9dVar == null || r9dVar.c <= 0) && lr7Var.P != (i = lr7Var.Q)) {
                    lr7Var.P = i;
                    lr7Var.U1(false);
                    break;
                }
                break;
            case 3:
                lr7Var.Z1();
                lr7Var.P1(0);
                lr7Var.W1(0, true);
                lr7Var.x1(0);
                lr7Var.v1(0);
                break;
            case 4:
                lr7Var.Z1();
                lr7Var.P1(1);
                lr7Var.W1(1, true);
                lr7Var.x1(1);
                lr7Var.v1(1);
                break;
            case 5:
                lr7Var.M1();
                break;
            case 6:
                lr7Var.g1();
                break;
            case 7:
                hr7[] hr7VarArr2 = lr7Var.b;
                pd4 pd4Var = lr7Var.b0;
                fd4[] fd4VarArr = lr7Var.Z;
                if (lr7Var.getParentLayout() != null) {
                    qn6Var = null;
                    for (e eVar : lr7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof qn6) {
                            qn6Var = (qn6) eVar;
                        }
                    }
                } else {
                    qn6Var = null;
                }
                boolean z3 = qn6Var != null && qn6Var.c0() == lr7Var;
                boolean z4 = gd4.e(qn6Var) && !gd4.b(lr7Var);
                boolean z5 = z3 && z4;
                pd4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), gd4.l(lr7Var));
                if (!z3 && lr7Var.d0) {
                    pd4Var.b();
                }
                if (z3 && !lr7Var.d0) {
                    for (nr7 nr7Var : lr7Var.s0) {
                        if (nr7Var != null) {
                            nr7Var.h = false;
                        }
                    }
                }
                lr7Var.d0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < fd4VarArr.length) {
                    boolean z7 = (z4 && gd4.d(hr7VarArr2[i2].g)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        nr7 g0 = lr7Var.g0(i2);
                        ?? r12 = hr7VarArr2[i2].g;
                        if (g0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof rb4) && childAt.getHeight() > 0) {
                                    rb4 rb4Var = (rb4) childAt;
                                    boolean z8 = z2;
                                    if (!rb4Var.P) {
                                        hr7VarArr = hr7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = rb4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(g0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        hr7VarArr2 = hr7VarArr;
                                        z2 = true;
                                    }
                                }
                                hr7VarArr = hr7VarArr2;
                                hr7VarArr2 = hr7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    lr7Var.Y1(i2);
                    fd4VarArr[i2].a.b(z7);
                    fd4VarArr[i2].a.c();
                    i2++;
                    hr7VarArr2 = hr7VarArr2;
                    z = false;
                    z2 = true;
                }
                pl.f3(lr7Var.a0, (z6 || z5) ? 100L : 400L);
                break;
            case 8:
                lr7Var.getClass();
                lr7Var.showDialog(new mr8((e) lr7Var, 3, true));
                break;
            case 9:
                lr7Var.G0();
                break;
            case 10:
                hr7[] hr7VarArr3 = lr7Var.b;
                if (lr7Var.w0) {
                    lr7Var.w0 = false;
                    lr7Var.T1(hr7VarArr3[0]);
                    lr7Var.T1(hr7VarArr3[1]);
                    break;
                }
                break;
            case 11:
                lr7Var.i1();
                break;
            case 12:
                lr7Var.l0(false);
                break;
            case 13:
                if (lr7Var.q0) {
                    lr7Var.q0 = false;
                    lr7Var.p0 = false;
                    lr7Var.T1(lr7Var.b[0]);
                    break;
                }
                break;
            case 14:
                lr7Var.getClass();
                lr7Var.presentFragment(new ls7(new qj4((Object) lr7Var, (byte) 19)));
                break;
            case 15:
                lr7Var.k0(true);
                break;
            case 16:
                lr7Var.k0(false);
                break;
            case 17:
                hr7[] hr7VarArr4 = lr7Var.b;
                if (lr7Var.i0 != 0) {
                    lr7Var.i0 = (byte) 0;
                    lr7Var.T1(hr7VarArr4[1]);
                    HashSet hashSet = lr7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(lr7Var.O1())) {
                            lr7Var.n0 = null;
                            break;
                        } else {
                            gr7 gr7Var = hr7VarArr4[1].g;
                            if (gr7Var == null) {
                                lr7Var.n0 = null;
                                break;
                            } else {
                                gr7Var.animate().cancel();
                                gr7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(j63.g).withEndAction(new mj7(lr7Var, gr7Var, b2)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                lr7Var.I.setVisibility(8);
                break;
        }
    }
}
