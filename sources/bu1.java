// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bu1 implements Runnable {
    public final /* synthetic */ rx1 a;

    public bu1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rx1 rx1Var = this.a;
        vh7 vh7Var = rx1Var.A5;
        if (vh7Var == null || rx1Var.u9 == null) {
            return;
        }
        int max = Math.max(0, vh7Var.k.ttl_period - (rx1Var.getConnectionsManager().getCurrentTime() - rx1Var.A5.k.date));
        rx1Var.u9.setSubtext(qo6.a0(null, null, 2131753807, max < 86400 ? an.h0(max, false, true) : qo6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        an.i3(rx1Var.v9, 1000L);
    }
}
