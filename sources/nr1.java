// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nr1 implements Runnable {
    public final /* synthetic */ cv1 a;

    public nr1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cv1 cv1Var = this.a;
        y57 y57Var = cv1Var.v5;
        if (y57Var == null || cv1Var.m9 == null) {
            return;
        }
        int max = Math.max(0, y57Var.k.ttl_period - (cv1Var.getConnectionsManager().getCurrentTime() - cv1Var.v5.k.date));
        cv1Var.m9.setSubtext(sc6.a0(null, null, 2131753838, max < 86400 ? gl.h0(max, false, true) : sc6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        gl.e3(cv1Var.n9, 1000L);
    }
}
