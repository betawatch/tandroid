// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class os7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;

    public /* synthetic */ os7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, kt7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        bq6 bq6Var;
        lt7[] lt7VarArr;
        qt7 ad;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.y0();
                break;
            case 1:
                pt7Var.S = null;
                pt7Var.t1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                pcd pcdVar = launchActivity != null ? launchActivity.g1 : null;
                if ((pcdVar == null || pcdVar.c <= 0) && pt7Var.P != (i = pt7Var.Q)) {
                    pt7Var.P = i;
                    pt7Var.a2(false);
                    break;
                }
                break;
            case 3:
                pt7Var.T1();
                break;
            case 4:
                pt7Var.m1();
                break;
            case 5:
                pt7Var.f2();
                pt7Var.W1(0);
                pt7Var.c2(0, true);
                pt7Var.E1(0);
                pt7Var.C1(0);
                break;
            case 6:
                pt7Var.f2();
                pt7Var.W1(1);
                pt7Var.c2(1, true);
                pt7Var.E1(1);
                pt7Var.C1(1);
                break;
            case 7:
                pt7Var.getClass();
                pt7Var.showDialog(new ut8((e) pt7Var, 3, true));
                break;
            case 8:
                pt7Var.K0();
                break;
            case 9:
                lt7[] lt7VarArr2 = pt7Var.b;
                ne4 ne4Var = pt7Var.b0;
                de4[] de4VarArr = pt7Var.Z;
                if (pt7Var.getParentLayout() != null) {
                    bq6Var = null;
                    for (e eVar : pt7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof bq6) {
                            bq6Var = (bq6) eVar;
                        }
                    }
                } else {
                    bq6Var = null;
                }
                boolean z3 = bq6Var != null && bq6Var.d0() == pt7Var;
                boolean z4 = ee4.e(bq6Var) && !ee4.b(pt7Var);
                boolean z5 = z3 && z4;
                ne4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), ee4.l(pt7Var));
                if (!z3 && pt7Var.d0) {
                    ne4Var.b();
                }
                if (z3 && !pt7Var.d0) {
                    for (rt7 rt7Var : pt7Var.s0) {
                        if (rt7Var != null) {
                            rt7Var.h = false;
                        }
                    }
                }
                pt7Var.d0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < de4VarArr.length) {
                    boolean z7 = (z4 && ee4.d(lt7VarArr2[i2].g)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        rt7 h0 = pt7Var.h0(i2);
                        ?? r12 = lt7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof pc4) && childAt.getHeight() > 0) {
                                    pc4 pc4Var = (pc4) childAt;
                                    boolean z8 = z2;
                                    if (!pc4Var.P) {
                                        lt7VarArr = lt7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = pc4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        lt7VarArr2 = lt7VarArr;
                                        z2 = true;
                                    }
                                }
                                lt7VarArr = lt7VarArr2;
                                lt7VarArr2 = lt7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    pt7Var.e2(i2);
                    de4VarArr[i2].a.b(z7);
                    de4VarArr[i2].a.c();
                    i2++;
                    lt7VarArr2 = lt7VarArr2;
                    z = false;
                    z2 = true;
                }
                bm.g3(pt7Var.a0, (z6 || z5) ? 100L : 400L);
                break;
            case 10:
                lt7[] lt7VarArr3 = pt7Var.b;
                if (pt7Var.w0) {
                    pt7Var.w0 = false;
                    pt7Var.Z1(lt7VarArr3[0]);
                    pt7Var.Z1(lt7VarArr3[1]);
                    break;
                }
                break;
            case 11:
                pt7Var.o1();
                break;
            case 12:
                pt7Var.n0(false);
                break;
            case 13:
                if (pt7Var.q0) {
                    pt7Var.q0 = false;
                    pt7Var.p0 = false;
                    pt7Var.Z1(pt7Var.b[0]);
                    break;
                }
                break;
            case 14:
                pt7Var.getClass();
                pt7Var.presentFragment(new ou7(new yl4((Object) pt7Var, (byte) 20)));
                break;
            case 15:
                pt7Var.m0(true);
                break;
            case 16:
                pt7Var.m0(false);
                break;
            case 17:
                lt7[] lt7VarArr4 = pt7Var.b;
                if (pt7Var.i0 != 0) {
                    pt7Var.i0 = (byte) 0;
                    pt7Var.Z1(lt7VarArr4[1]);
                    HashSet hashSet = pt7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(pt7Var.V1())) {
                            pt7Var.n0 = null;
                            break;
                        } else {
                            kt7 kt7Var = lt7VarArr4[1].g;
                            if (kt7Var == null) {
                                pt7Var.n0 = null;
                                break;
                            } else {
                                kt7Var.animate().cancel();
                                kt7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(f73.g).withEndAction(new il7(pt7Var, kt7Var, (byte) 11)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                pt7Var.I.setVisibility(8);
                break;
        }
    }
}
