// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class us1 implements Runnable {
    public final /* synthetic */ gw1 a;

    public us1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gw1 gw1Var = this.a;
        ab7 ab7Var = gw1Var.v5;
        if (ab7Var == null || gw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, ab7Var.k.ttl_period - (gw1Var.getConnectionsManager().getCurrentTime() - gw1Var.v5.k.date));
        gw1Var.n9.setSubtext(hi6.a0(null, null, 2131753839, max < 86400 ? bm.h0(max, false, true) : hi6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        bm.g3(gw1Var.o9, 1000L);
    }
}
