// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ei5 implements Runnable {
    public final /* synthetic */ rk5 a;

    public ei5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rk5 rk5Var = this.a;
        t3b t3bVar = rk5Var.M1;
        yj5 yj5Var = rk5Var.N1;
        if (yj5Var == null || rk5Var.L) {
            return;
        }
        bg2 bg2Var = rk5Var.S2;
        int i = bg2Var != null ? bg2Var.b.schedule_date : rk5Var.b4;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(rk5Var.m1.a).getCurrentTime();
            if (currentTime >= 86400) {
                yj5Var.l(on6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                yj5Var.l(cm.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && t3bVar.getTag() == null) {
                    t3bVar.setTag(1);
                    t3bVar.l(on6.M0(2131742959, null), false);
                }
            }
            rk5Var.O1.l(on6.W(3, i, true), false);
            cm.g3(rk5Var.n4, 1000L);
        }
    }
}
