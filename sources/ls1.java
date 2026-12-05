// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ls1 implements Runnable {
    public final /* synthetic */ bw1 a;

    public ls1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bw1 bw1Var = this.a;
        e97 e97Var = bw1Var.v5;
        if (e97Var == null || bw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, e97Var.k.ttl_period - (bw1Var.getConnectionsManager().getCurrentTime() - bw1Var.v5.k.date));
        bw1Var.n9.setSubtext(ag6.a0(null, null, 2131753838, max < 86400 ? pl.h0(max, false, true) : ag6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        pl.f3(bw1Var.o9, 1000L);
    }
}
