// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ gp0(long j, hw1 hw1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = hw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hw1 hw1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                m41.b0(hw1Var).I(R.raw.stars_topup, jh6.M0(2131744668, null), am.V2(jh6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                hw1Var.getMessagesController().e3(0, j, true);
                break;
            case 2:
                hw1Var.e6.put(j, 0);
                r9c r9cVar = hw1Var.g2;
                if (r9cVar != null) {
                    r9cVar.setAllTopicsHidden(false);
                }
                if (j == hw1Var.s4) {
                    hw1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                hw1 hw1Var2 = this.b;
                e41 v = m41.v(hw1Var2.getParentActivity(), hw1Var2, null, 1, this.c, 1, hw1Var2.getThemedColor(jwb.uj), hw1Var2.getThemedColor(jwb.wj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                hw1Var.presentFragment(hw1.ha(j));
                break;
            case 5:
                hw1Var.presentFragment(ProfileActivity.b3(j));
                break;
            case 6:
                hw1Var.h9(j);
                break;
            default:
                hw1Var.presentFragment(new ProfileActivity(xz6.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ gp0(hw1 hw1Var, long j, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = j;
    }
}
