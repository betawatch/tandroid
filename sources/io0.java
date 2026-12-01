// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ io0(long j, ov1 ov1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = ov1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ov1 ov1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                p31.b0(ov1Var).I(R.raw.stars_topup, ve6.M0(2131744741, null), gl.T2(ve6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                ov1Var.getMessagesController().e3(0, j, true);
                break;
            case 2:
                ov1Var.e6.put(j, 0);
                o6c o6cVar = ov1Var.g2;
                if (o6cVar != null) {
                    o6cVar.setAllTopicsHidden(false);
                }
                if (j == ov1Var.s4) {
                    ov1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                ov1 ov1Var2 = this.b;
                h31 v = p31.v(ov1Var2.getParentActivity(), ov1Var2, null, 1, this.c, 1, ov1Var2.getThemedColor(ctb.wj), ov1Var2.getThemedColor(ctb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                ov1Var.presentFragment(ov1.fa(j));
                break;
            case 5:
                ov1Var.presentFragment(ProfileActivity.P2(j));
                break;
            case 6:
                ov1Var.f9(j);
                break;
            default:
                ov1Var.presentFragment(new ProfileActivity(sw6.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ io0(ov1 ov1Var, long j, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = j;
    }
}
