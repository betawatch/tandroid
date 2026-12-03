// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ uo0(long j, bw1 bw1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = bw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bw1 bw1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                b41.b0(bw1Var).I(R.raw.stars_topup, of6.M0(2131744735, null), ol.T2(of6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                bw1Var.getMessagesController().d3(0, j, true);
                break;
            case 2:
                bw1Var.e6.put(j, 0);
                i7c i7cVar = bw1Var.g2;
                if (i7cVar != null) {
                    i7cVar.setAllTopicsHidden(false);
                }
                if (j == bw1Var.s4) {
                    bw1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                bw1 bw1Var2 = this.b;
                t31 v = b41.v(bw1Var2.getParentActivity(), bw1Var2, null, 1, this.c, 1, bw1Var2.getThemedColor(wtb.wj), bw1Var2.getThemedColor(wtb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                bw1Var.presentFragment(bw1.ga(j));
                break;
            case 5:
                bw1Var.presentFragment(ProfileActivity.Q2(j));
                break;
            case 6:
                bw1Var.g9(j);
                break;
            default:
                bw1Var.presentFragment(new ProfileActivity(my6.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ uo0(bw1 bw1Var, long j, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = j;
    }
}
