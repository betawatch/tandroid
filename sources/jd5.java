// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jd5 implements Runnable {
    public final /* synthetic */ vf5 a;

    public jd5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vf5 vf5Var = this.a;
        wva wvaVar = vf5Var.J1;
        df5 df5Var = vf5Var.K1;
        if (df5Var == null || vf5Var.I) {
            return;
        }
        ze2 ze2Var = vf5Var.P2;
        int i = ze2Var != null ? ze2Var.b.schedule_date : vf5Var.Y3;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(vf5Var.j1.a).getCurrentTime();
            if (currentTime >= 86400) {
                df5Var.l(ii6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                df5Var.l(bm.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && wvaVar.getTag() == null) {
                    wvaVar.setTag(1);
                    wvaVar.l(ii6.M0(2131742995, null), false);
                }
            }
            vf5Var.L1.l(ii6.W(3, i, true), false);
            bm.g3(vf5Var.k4, 1000L);
        }
    }
}
