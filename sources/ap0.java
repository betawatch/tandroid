// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ap0(long j, gw1 gw1Var) {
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
                h41.b0(gw1Var).I(R.raw.stars_topup, fg6.M0(2131744691, null), ul.U2(fg6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                gw1Var.getMessagesController().e3(0, j, true);
                break;
            case 2:
                gw1Var.e6.put(j, 0);
                d9c d9cVar = gw1Var.g2;
                if (d9cVar != null) {
                    d9cVar.setAllTopicsHidden(false);
                }
                if (j == gw1Var.s4) {
                    gw1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                gw1 gw1Var2 = this.b;
                z31 v = h41.v(gw1Var2.getParentActivity(), gw1Var2, null, 1, this.c, 1, gw1Var2.getThemedColor(svb.uj), gw1Var2.getThemedColor(svb.wj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                gw1Var.presentFragment(gw1.ga(j));
                break;
            case 5:
                gw1Var.presentFragment(ProfileActivity.a3(j));
                break;
            case 6:
                gw1Var.g9(j);
                break;
            default:
                gw1Var.presentFragment(new ProfileActivity(ez6.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ ap0(gw1 gw1Var, long j, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = j;
    }
}
