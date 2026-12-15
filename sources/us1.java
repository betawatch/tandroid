// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class us1 implements Runnable {
    public final /* synthetic */ gw1 a;

    public us1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gw1 gw1Var = this.a;
        bb7 bb7Var = gw1Var.v5;
        if (bb7Var == null || gw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, bb7Var.k.ttl_period - (gw1Var.getConnectionsManager().getCurrentTime() - gw1Var.v5.k.date));
        gw1Var.n9.setSubtext(ii6.a0(null, null, 2131753839, max < 86400 ? bm.h0(max, false, true) : ii6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        bm.g3(gw1Var.o9, 1000L);
    }
}
