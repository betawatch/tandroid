// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cj5 implements Runnable {
    public final /* synthetic */ pl5 a;

    public cj5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pl5 pl5Var = this.a;
        i5b i5bVar = pl5Var.M1;
        xk5 xk5Var = pl5Var.N1;
        if (xk5Var == null || pl5Var.L) {
            return;
        }
        wg2 wg2Var = pl5Var.S2;
        int i = wg2Var != null ? wg2Var.b.schedule_date : pl5Var.b4;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(pl5Var.m1.a).getCurrentTime();
            if (currentTime >= 86400) {
                xk5Var.l(qo6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                xk5Var.l(an.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && i5bVar.getTag() == null) {
                    i5bVar.setTag(1);
                    i5bVar.l(qo6.M0(2131742886, null), false);
                }
            }
            pl5Var.O1.l(qo6.W(3, i, true), false);
            an.i3(pl5Var.n4, 1000L);
        }
    }
}
