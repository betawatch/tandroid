// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class au1 implements Runnable {
    public final /* synthetic */ qx1 a;

    public au1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qx1 qx1Var = this.a;
        hh7 hh7Var = qx1Var.A5;
        if (hh7Var == null || qx1Var.u9 == null) {
            return;
        }
        int max = Math.max(0, hh7Var.k.ttl_period - (qx1Var.getConnectionsManager().getCurrentTime() - qx1Var.A5.k.date));
        qx1Var.u9.setSubtext(oo6.a0(null, null, 2131753807, max < 86400 ? an.h0(max, false, true) : oo6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        an.i3(qx1Var.v9, 1000L);
    }
}
