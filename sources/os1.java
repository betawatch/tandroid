// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class os1 implements Runnable {
    public final /* synthetic */ yv1 a;

    public os1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yv1 yv1Var = this.a;
        xa7 xa7Var = yv1Var.A5;
        if (xa7Var == null || yv1Var.u9 == null) {
            return;
        }
        int max = Math.max(0, xa7Var.k.ttl_period - (yv1Var.getConnectionsManager().getCurrentTime() - yv1Var.A5.k.date));
        yv1Var.u9.setSubtext(ki6.a0(null, null, 2131753807, max < 86400 ? nm.h0(max, false, true) : ki6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        nm.i3(yv1Var.v9, 1000L);
    }
}
