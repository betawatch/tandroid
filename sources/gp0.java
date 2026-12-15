// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ gp0(long j, gw1 gw1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gw1 gw1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                m41.b0(gw1Var).I(R.raw.stars_topup, fi6.M0(2131744652, null), bm.V2(fi6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                gw1Var.getMessagesController().e3(0, j, true);
                break;
            case 2:
                gw1Var.e6.put(j, 0);
                kbc kbcVar = gw1Var.g2;
                if (kbcVar != null) {
                    kbcVar.setAllTopicsHidden(false);
                }
                if (j == gw1Var.s4) {
                    gw1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                gw1 gw1Var2 = this.b;
                e41 v = m41.v(gw1Var2.getParentActivity(), gw1Var2, null, 1, this.c, 1, gw1Var2.getThemedColor(vxb.oj), gw1Var2.getThemedColor(vxb.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                gw1Var.presentFragment(gw1.da(j));
                break;
            case 5:
                gw1Var.presentFragment(ProfileActivity.b3(j));
                break;
            case 6:
                gw1Var.d9(j);
                break;
            default:
                gw1Var.presentFragment(new ProfileActivity(a37.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ gp0(gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = j;
    }
}
