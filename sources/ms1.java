// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ms1 implements Runnable {
    public final /* synthetic */ cw1 a;

    public ms1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cw1 cw1Var = this.a;
        u87 u87Var = cw1Var.v5;
        if (u87Var == null || cw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, u87Var.k.ttl_period - (cw1Var.getConnectionsManager().getCurrentTime() - cw1Var.v5.k.date));
        cw1Var.n9.setSubtext(qf6.a0(null, null, 2131753838, max < 86400 ? pl.h0(max, false, true) : qf6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        pl.f3(cw1Var.o9, 1000L);
    }
}
