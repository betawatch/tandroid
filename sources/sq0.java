// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ sq0(long j, rx1 rx1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = rx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rx1 rx1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                x51.b0(rx1Var).I(R.raw.stars_topup, qo6.M0(2131744545, null), an.X2(qo6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                rx1Var.getMessagesController().j3(0, j, true);
                break;
            case 2:
                rx1Var.j6.put(j, 0);
                m5e m5eVar = rx1Var.k2;
                if (m5eVar != null) {
                    m5eVar.setAllTopicsHidden(false);
                }
                if (j == rx1Var.w4) {
                    rx1Var.H0.J(false);
                    break;
                }
                break;
            case 3:
                rx1 rx1Var2 = this.b;
                q51 v = x51.v(rx1Var2.getParentActivity(), rx1Var2, null, 1, this.c, 1, rx1Var2.getThemedColor(ord.oj), rx1Var2.getThemedColor(ord.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                rx1Var.presentFragment(rx1.ra(j));
                break;
            case 5:
                rx1Var.presentFragment(ProfileActivity.m3(j));
                break;
            case 6:
                rx1Var.r9(j);
                break;
            default:
                rx1Var.presentFragment(new ProfileActivity(qz6.j(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ sq0(rx1 rx1Var, long j, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = j;
    }
}
