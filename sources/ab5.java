// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ab5 implements Runnable {
    public final /* synthetic */ nd5 a;

    public ab5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nd5 nd5Var = this.a;
        gta gtaVar = nd5Var.J1;
        uc5 uc5Var = nd5Var.K1;
        if (uc5Var == null || nd5Var.I) {
            return;
        }
        le2 le2Var = nd5Var.P2;
        int i = le2Var != null ? le2Var.b.schedule_date : nd5Var.Y3;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(nd5Var.j1.a).getCurrentTime();
            if (currentTime >= 86400) {
                uc5Var.l(ag6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                uc5Var.l(pl.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && gtaVar.getTag() == null) {
                    gtaVar.setTag(1);
                    gtaVar.l(ag6.M0(2131743034, null), false);
                }
            }
            nd5Var.L1.l(ag6.W(3, i, true), false);
            pl.f3(nd5Var.k4, 1000L);
        }
    }
}
