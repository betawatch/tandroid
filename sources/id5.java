// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class id5 implements Runnable {
    public final /* synthetic */ uf5 a;

    public id5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uf5 uf5Var = this.a;
        vva vvaVar = uf5Var.J1;
        cf5 cf5Var = uf5Var.K1;
        if (cf5Var == null || uf5Var.I) {
            return;
        }
        ze2 ze2Var = uf5Var.P2;
        int i = ze2Var != null ? ze2Var.b.schedule_date : uf5Var.Y3;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(uf5Var.j1.a).getCurrentTime();
            if (currentTime >= 86400) {
                cf5Var.l(hi6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                cf5Var.l(bm.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && vvaVar.getTag() == null) {
                    vvaVar.setTag(1);
                    vvaVar.l(hi6.M0(2131742995, null), false);
                }
            }
            uf5Var.L1.l(hi6.W(3, i, true), false);
            bm.g3(uf5Var.k4, 1000L);
        }
    }
}
