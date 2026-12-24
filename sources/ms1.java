// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ms1 implements Runnable {
    public final /* synthetic */ zv1 a;

    public ms1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zv1 zv1Var = this.a;
        fc7 fc7Var = zv1Var.w5;
        if (fc7Var == null || zv1Var.p9 == null) {
            return;
        }
        int max = Math.max(0, fc7Var.k.ttl_period - (zv1Var.getConnectionsManager().getCurrentTime() - zv1Var.w5.k.date));
        zv1Var.p9.setSubtext(wi6.a0(null, null, 2131753839, max < 86400 ? bm.h0(max, false, true) : wi6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        bm.h3(zv1Var.q9, 1000L);
    }
}
