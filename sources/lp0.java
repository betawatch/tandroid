// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ lp0(long j, ku1 ku1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = ku1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ku1 ku1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                d41.b0(ku1Var).I(R.raw.stars_topup, md6.M0(2131744509, null), pm.X2(md6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                ku1Var.getMessagesController().h3(0, j, true);
                break;
            case 2:
                ku1Var.j6.put(j, 0);
                c8f c8fVar = ku1Var.k2;
                if (c8fVar != null) {
                    c8fVar.setAllTopicsHidden(false);
                }
                if (j == ku1Var.w4) {
                    ku1Var.H0.J(false);
                    break;
                }
                break;
            case 3:
                ku1 ku1Var2 = this.b;
                w31 v = d41.v(ku1Var2.getParentActivity(), ku1Var2, null, 1, this.c, 1, ku1Var2.getThemedColor(eve.oj), ku1Var2.getThemedColor(eve.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                ku1Var.presentFragment(ku1.ra(j));
                break;
            case 5:
                ku1Var.presentFragment(ProfileActivity.m3(j));
                break;
            case 6:
                ku1Var.r9(j);
                break;
            default:
                ku1Var.presentFragment(new ProfileActivity(s98.i(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ lp0(ku1 ku1Var, long j, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = j;
    }
}
