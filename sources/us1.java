// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class us1 implements Runnable {
    public final /* synthetic */ gw1 a;

    public us1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gw1 gw1Var = this.a;
        db7 db7Var = gw1Var.v5;
        if (db7Var == null || gw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, db7Var.k.ttl_period - (gw1Var.getConnectionsManager().getCurrentTime() - gw1Var.v5.k.date));
        gw1Var.n9.setSubtext(ki6.a0(null, null, 2131753839, max < 86400 ? bm.h0(max, false, true) : ki6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        bm.g3(gw1Var.o9, 1000L);
    }
}
