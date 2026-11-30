// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nr1 implements Runnable {
    public final /* synthetic */ cv1 a;

    public nr1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cv1 cv1Var = this.a;
        a77 a77Var = cv1Var.v5;
        if (a77Var == null || cv1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, a77Var.k.ttl_period - (cv1Var.getConnectionsManager().getCurrentTime() - cv1Var.v5.k.date));
        cv1Var.n9.setSubtext(xd6.a0(null, null, 2131753838, max < 86400 ? hl.h0(max, false, true) : xd6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        hl.e3(cv1Var.o9, 1000L);
    }
}
