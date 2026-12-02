// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                p31.b0(ov1Var).I(R.raw.stars_topup, ue6.M0(2131744736, null), gl.T2(ue6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                ov1Var.getMessagesController().e3(0, j, true);
                break;
            case 2:
                ov1Var.e6.put(j, 0);
                q6c q6cVar = ov1Var.g2;
                if (q6cVar != null) {
                    q6cVar.setAllTopicsHidden(false);
                }
                if (j == ov1Var.s4) {
                    ov1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                ov1 ov1Var2 = this.b;
                h31 v = p31.v(ov1Var2.getParentActivity(), ov1Var2, null, 1, this.c, 1, ov1Var2.getThemedColor(etb.wj), ov1Var2.getThemedColor(etb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                ov1Var.presentFragment(ov1.ga(j));
                break;
            case 5:
                ov1Var.presentFragment(ProfileActivity.Q2(j));
                break;
            case 6:
                ov1Var.g9(j);
                break;
            default:
                ov1Var.presentFragment(new ProfileActivity(rw6.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ io0(ov1 ov1Var, long j, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = j;
    }
}
