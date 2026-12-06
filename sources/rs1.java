// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rs1 implements Runnable {
    public final /* synthetic */ gw1 a;

    public rs1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gw1 gw1Var = this.a;
        k97 k97Var = gw1Var.v5;
        if (k97Var == null || gw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, k97Var.k.ttl_period - (gw1Var.getConnectionsManager().getCurrentTime() - gw1Var.v5.k.date));
        gw1Var.n9.setSubtext(fg6.a0(null, null, 2131753838, max < 86400 ? ul.h0(max, false, true) : fg6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        ul.f3(gw1Var.o9, 1000L);
    }
}
