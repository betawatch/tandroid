// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ fp0(long j, kw1 kw1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = kw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kw1 kw1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                m41.b0(kw1Var).I(R.raw.stars_topup, kh6.M0(2131744682, null), bm.V2(kh6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                kw1Var.getMessagesController().e3(0, j, true);
                break;
            case 2:
                kw1Var.e6.put(j, 0);
                x9c x9cVar = kw1Var.g2;
                if (x9cVar != null) {
                    x9cVar.setAllTopicsHidden(false);
                }
                if (j == kw1Var.s4) {
                    kw1Var.D0.J(false);
                    break;
                }
                break;
            case 3:
                kw1 kw1Var2 = this.b;
                e41 v = m41.v(kw1Var2.getParentActivity(), kw1Var2, null, 1, this.c, 1, kw1Var2.getThemedColor(nwb.uj), kw1Var2.getThemedColor(nwb.wj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 4:
                kw1Var.presentFragment(kw1.ga(j));
                break;
            case 5:
                kw1Var.presentFragment(ProfileActivity.a3(j));
                break;
            case 6:
                kw1Var.g9(j);
                break;
            default:
                kw1Var.presentFragment(new ProfileActivity(j07.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ fp0(kw1 kw1Var, long j, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = j;
    }
}
