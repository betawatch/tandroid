// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ep0(long j, zv1 zv1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = zv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zv1 zv1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                j41.b0(zv1Var).I(R.raw.stars_topup, wi6.M0(2131744573, null), bm.W2(wi6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                break;
            case 1:
                zv1Var.getMessagesController().g3(0, j, true);
                break;
            case 2:
                zv1Var.f6.put(j, 0);
                kec kecVar = zv1Var.h2;
                if (kecVar != null) {
                    kecVar.setAllTopicsHidden(false);
                }
                if (j == zv1Var.t4) {
                    zv1Var.E0.J(false);
                    break;
                }
                break;
            case 3:
                zv1Var.presentFragment(zv1.fa(j));
                break;
            case 4:
                zv1Var.presentFragment(ProfileActivity.d3(j));
                break;
            case 5:
                zv1 zv1Var2 = this.b;
                b41 v = j41.v(zv1Var2.getParentActivity(), zv1Var2, null, 1, this.c, 1, zv1Var2.getThemedColor(p0c.oj), zv1Var2.getThemedColor(p0c.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                break;
            case 6:
                zv1Var.f9(j);
                break;
            default:
                zv1Var.presentFragment(new ProfileActivity(j47.k(j, "user_id"), null));
                break;
        }
    }

    public /* synthetic */ ep0(zv1 zv1Var, long j, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = j;
    }
}
