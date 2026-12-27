// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ sq0(long j, qx1 qx1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = qx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qx1 qx1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                w51.b0(qx1Var).I(R.raw.stars_topup, oo6.M0(2131744545, null), an.X2(oo6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                qx1Var.getMessagesController().j3(0, j, true);
                break;
            case 2:
                qx1Var.j6.put(j, 0);
                z3e z3eVar = qx1Var.k2;
                if (z3eVar != null) {
                    z3eVar.setAllTopicsHidden(false);
                }
                if (j == qx1Var.w4) {
                    qx1Var.H0.J(false);
                    break;
                }
                break;
            case 3:
                qx1 qx1Var2 = this.b;
                p51 v = w51.v(qx1Var2.getParentActivity(), qx1Var2, null, 1, this.c, 1, qx1Var2.getThemedColor(fqd.oj), qx1Var2.getThemedColor(fqd.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                qx1Var.presentFragment(qx1.ra(j));
                break;
            case 5:
                qx1Var.presentFragment(ProfileActivity.m3(j));
                break;
            case 6:
                qx1Var.r9(j);
                break;
            default:
                qx1Var.presentFragment(new ProfileActivity(cz6.j(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ sq0(qx1 qx1Var, long j, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = j;
    }
}
