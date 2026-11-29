// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ls1 implements Runnable {
    public final /* synthetic */ zv1 a;

    public ls1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zv1 zv1Var = this.a;
        s67 s67Var = zv1Var.v5;
        if (s67Var == null || zv1Var.m9 == null) {
            return;
        }
        int max = Math.max(0, s67Var.k.ttl_period - (zv1Var.getConnectionsManager().getCurrentTime() - zv1Var.v5.k.date));
        zv1Var.m9.setSubtext(nd6.a0(null, null, 2131753814, max < 86400 ? hm.g0(max, false, true) : nd6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        hm.d3(zv1Var.n9, 1000L);
    }
}
