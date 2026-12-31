// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class op0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ op0(long j, wu1 wu1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = wu1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wu1 wu1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                j41.b0(wu1Var).I(R.raw.stars_topup, rf6.M0(2131744510, null), pm.X2(rf6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                wu1Var.getMessagesController().h3(0, j, true);
                break;
            case 2:
                wu1Var.j6.put(j, 0);
                z7f z7fVar = wu1Var.k2;
                if (z7fVar != null) {
                    z7fVar.setAllTopicsHidden(false);
                }
                if (j == wu1Var.w4) {
                    wu1Var.H0.J(false);
                    break;
                }
                break;
            case 3:
                wu1 wu1Var2 = this.b;
                c41 v = j41.v(wu1Var2.getParentActivity(), wu1Var2, null, 1, this.c, 1, wu1Var2.getThemedColor(ave.oj), wu1Var2.getThemedColor(ave.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                wu1Var.presentFragment(wu1.ra(j));
                break;
            case 5:
                wu1Var.presentFragment(ProfileActivity.m3(j));
                break;
            case 6:
                wu1Var.r9(j);
                break;
            default:
                wu1Var.presentFragment(new ProfileActivity(dd8.i(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ op0(wu1 wu1Var, long j, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = j;
    }
}
