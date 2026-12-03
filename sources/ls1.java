// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ls1 implements Runnable {
    public final /* synthetic */ bw1 a;

    public ls1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bw1 bw1Var = this.a;
        s87 s87Var = bw1Var.v5;
        if (s87Var == null || bw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, s87Var.k.ttl_period - (bw1Var.getConnectionsManager().getCurrentTime() - bw1Var.v5.k.date));
        bw1Var.n9.setSubtext(of6.a0(null, null, 2131753838, max < 86400 ? ol.h0(max, false, true) : of6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        ol.e3(bw1Var.o9, 1000L);
    }
}
