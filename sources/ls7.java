// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt7 b;

    public /* synthetic */ ls7(mt7 mt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, ht7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        yp6 yp6Var;
        it7[] it7VarArr;
        nt7 ad;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.y0();
                break;
            case 1:
                mt7Var.S = null;
                mt7Var.t1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                lcd lcdVar = launchActivity != null ? launchActivity.g1 : null;
                if ((lcdVar == null || lcdVar.c <= 0) && mt7Var.P != (i = mt7Var.Q)) {
                    mt7Var.P = i;
                    mt7Var.a2(false);
                    break;
                }
                break;
            case 3:
                mt7Var.T1();
                break;
            case 4:
                mt7Var.m1();
                break;
            case 5:
                mt7Var.f2();
                mt7Var.W1(0);
                mt7Var.c2(0, true);
                mt7Var.E1(0);
                mt7Var.C1(0);
                break;
            case 6:
                mt7Var.f2();
                mt7Var.W1(1);
                mt7Var.c2(1, true);
                mt7Var.E1(1);
                mt7Var.C1(1);
                break;
            case 7:
                mt7Var.getClass();
                mt7Var.showDialog(new rt8((e) mt7Var, 3, true));
                break;
            case 8:
                mt7Var.K0();
                break;
            case 9:
                it7[] it7VarArr2 = mt7Var.b;
                me4 me4Var = mt7Var.b0;
                ce4[] ce4VarArr = mt7Var.Z;
                if (mt7Var.getParentLayout() != null) {
                    yp6Var = null;
                    for (e eVar : mt7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof yp6) {
                            yp6Var = (yp6) eVar;
                        }
                    }
                } else {
                    yp6Var = null;
                }
                boolean z3 = yp6Var != null && yp6Var.d0() == mt7Var;
                boolean z4 = de4.e(yp6Var) && !de4.b(mt7Var);
                boolean z5 = z3 && z4;
                me4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), de4.l(mt7Var));
                if (!z3 && mt7Var.d0) {
                    me4Var.b();
                }
                if (z3 && !mt7Var.d0) {
                    for (ot7 ot7Var : mt7Var.s0) {
                        if (ot7Var != null) {
                            ot7Var.h = false;
                        }
                    }
                }
                mt7Var.d0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < ce4VarArr.length) {
                    boolean z7 = (z4 && de4.d(it7VarArr2[i2].g)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        ot7 h0 = mt7Var.h0(i2);
                        ?? r12 = it7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof oc4) && childAt.getHeight() > 0) {
                                    oc4 oc4Var = (oc4) childAt;
                                    boolean z8 = z2;
                                    if (!oc4Var.P) {
                                        it7VarArr = it7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = oc4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        it7VarArr2 = it7VarArr;
                                        z2 = true;
                                    }
                                }
                                it7VarArr = it7VarArr2;
                                it7VarArr2 = it7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    mt7Var.e2(i2);
                    ce4VarArr[i2].a.b(z7);
                    ce4VarArr[i2].a.c();
                    i2++;
                    it7VarArr2 = it7VarArr2;
                    z = false;
                    z2 = true;
                }
                bm.g3(mt7Var.a0, (z6 || z5) ? 100L : 400L);
                break;
            case 10:
                it7[] it7VarArr3 = mt7Var.b;
                if (mt7Var.w0) {
                    mt7Var.w0 = false;
                    mt7Var.Z1(it7VarArr3[0]);
                    mt7Var.Z1(it7VarArr3[1]);
                    break;
                }
                break;
            case 11:
                mt7Var.o1();
                break;
            case 12:
                mt7Var.n0(false);
                break;
            case 13:
                if (mt7Var.q0) {
                    mt7Var.q0 = false;
                    mt7Var.p0 = false;
                    mt7Var.Z1(mt7Var.b[0]);
                    break;
                }
                break;
            case 14:
                mt7Var.getClass();
                mt7Var.presentFragment(new lu7(new xl4((Object) mt7Var, (byte) 20)));
                break;
            case 15:
                mt7Var.m0(true);
                break;
            case 16:
                mt7Var.m0(false);
                break;
            case 17:
                it7[] it7VarArr4 = mt7Var.b;
                if (mt7Var.i0 != 0) {
                    mt7Var.i0 = (byte) 0;
                    mt7Var.Z1(it7VarArr4[1]);
                    HashSet hashSet = mt7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(mt7Var.V1())) {
                            mt7Var.n0 = null;
                            break;
                        } else {
                            ht7 ht7Var = it7VarArr4[1].g;
                            if (ht7Var == null) {
                                mt7Var.n0 = null;
                                break;
                            } else {
                                ht7Var.animate().cancel();
                                ht7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(f73.g).withEndAction(new fl7(mt7Var, ht7Var, (byte) 11)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                mt7Var.I.setVisibility(8);
                break;
        }
    }
}
