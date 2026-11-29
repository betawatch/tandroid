// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q85 implements Runnable {
    public final /* synthetic */ db5 a;

    public q85(db5 db5Var) {
        this.a = db5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        db5 db5Var = this.a;
        yoa yoaVar = db5Var.N1;
        ka5 ka5Var = db5Var.O1;
        if (ka5Var == null || db5Var.J) {
            return;
        }
        be2 be2Var = db5Var.T2;
        int i = be2Var != null ? be2Var.b.schedule_date : db5Var.c4;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(db5Var.n1.a).getCurrentTime();
            if (currentTime >= 86400) {
                ka5Var.l(nd6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                ka5Var.l(hm.j0(Math.abs(currentTime)), false);
                if (currentTime < 0 && yoaVar.getTag() == null) {
                    yoaVar.setTag(1);
                    yoaVar.l(nd6.M0(2131743061, null), false);
                }
            }
            db5Var.P1.l(nd6.W(3, i, true), false);
            hm.d3(db5Var.o4, 1000L);
        }
    }
}
