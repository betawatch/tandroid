// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mt1 implements Runnable {
    public final /* synthetic */ zw1 a;

    public mt1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zw1 zw1Var = this.a;
        ug7 ug7Var = zw1Var.y5;
        if (ug7Var == null || zw1Var.r9 == null) {
            return;
        }
        int max = Math.max(0, ug7Var.k.ttl_period - (zw1Var.getConnectionsManager().getCurrentTime() - zw1Var.y5.k.date));
        zw1Var.r9.setSubtext(on6.a0(null, null, 2131753839, max < 86400 ? cm.h0(max, false, true) : on6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        cm.g3(zw1Var.s9, 1000L);
    }
}
