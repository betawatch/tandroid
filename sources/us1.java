// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class us1 implements Runnable {
    public final /* synthetic */ hw1 a;

    public us1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hw1 hw1Var = this.a;
        ca7 ca7Var = hw1Var.v5;
        if (ca7Var == null || hw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, ca7Var.k.ttl_period - (hw1Var.getConnectionsManager().getCurrentTime() - hw1Var.v5.k.date));
        hw1Var.n9.setSubtext(jh6.a0(null, null, 2131753839, max < 86400 ? am.h0(max, false, true) : jh6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        am.g3(hw1Var.o9, 1000L);
    }
}
