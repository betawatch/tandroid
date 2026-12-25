// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gu1 implements Runnable {
    public final /* synthetic */ wx1 a;

    public gu1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wx1 wx1Var = this.a;
        qh7 qh7Var = wx1Var.z5;
        if (qh7Var == null || wx1Var.t9 == null) {
            return;
        }
        int max = Math.max(0, qh7Var.k.ttl_period - (wx1Var.getConnectionsManager().getCurrentTime() - wx1Var.z5.k.date));
        wx1Var.t9.setSubtext(uo6.a0(null, null, 2131753807, max < 86400 ? cn.h0(max, false, true) : uo6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        cn.h3(wx1Var.u9, 1000L);
    }
}
