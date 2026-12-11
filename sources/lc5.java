// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lc5 implements Runnable {
    public final /* synthetic */ xe5 a;

    public lc5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xe5 xe5Var = this.a;
        kua kuaVar = xe5Var.J1;
        fe5 fe5Var = xe5Var.K1;
        if (fe5Var == null || xe5Var.I) {
            return;
        }
        te2 te2Var = xe5Var.P2;
        int i = te2Var != null ? te2Var.b.schedule_date : xe5Var.Y3;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(xe5Var.j1.a).getCurrentTime();
            if (currentTime >= 86400) {
                fe5Var.l(jh6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                fe5Var.l(am.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && kuaVar.getTag() == null) {
                    kuaVar.setTag(1);
                    kuaVar.l(jh6.M0(2131743012, null), false);
                }
            }
            xe5Var.L1.l(jh6.W(3, i, true), false);
            am.g3(xe5Var.k4, 1000L);
        }
    }
}
