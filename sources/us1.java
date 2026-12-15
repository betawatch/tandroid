// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class us1 implements Runnable {
    public final /* synthetic */ gw1 a;

    public us1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gw1 gw1Var = this.a;
        xa7 xa7Var = gw1Var.v5;
        if (xa7Var == null || gw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, xa7Var.k.ttl_period - (gw1Var.getConnectionsManager().getCurrentTime() - gw1Var.v5.k.date));
        gw1Var.n9.setSubtext(fi6.a0(null, null, 2131753839, max < 86400 ? bm.h0(max, false, true) : fi6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        bm.g3(gw1Var.o9, 1000L);
    }
}
