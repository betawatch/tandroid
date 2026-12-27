// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aj5 implements Runnable {
    public final /* synthetic */ nl5 a;

    public aj5(nl5 nl5Var) {
        this.a = nl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nl5 nl5Var = this.a;
        j4b j4bVar = nl5Var.M1;
        vk5 vk5Var = nl5Var.N1;
        if (vk5Var == null || nl5Var.L) {
            return;
        }
        vg2 vg2Var = nl5Var.S2;
        int i = vg2Var != null ? vg2Var.b.schedule_date : nl5Var.b4;
        if (i != 0) {
            int currentTime = i - ConnectionsManager.getInstance(nl5Var.m1.a).getCurrentTime();
            if (currentTime >= 86400) {
                vk5Var.l(oo6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
            } else {
                vk5Var.l(an.k0(Math.abs(currentTime)), false);
                if (currentTime < 0 && j4bVar.getTag() == null) {
                    j4bVar.setTag(1);
                    j4bVar.l(oo6.M0(2131742886, null), false);
                }
            }
            nl5Var.O1.l(oo6.W(3, i, true), false);
            an.i3(nl5Var.n4, 1000L);
        }
    }
}
