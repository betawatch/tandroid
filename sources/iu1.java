// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iu1 implements Runnable {
    public final /* synthetic */ yx1 a;

    public iu1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yx1 yx1Var = this.a;
        fi7 fi7Var = yx1Var.z5;
        if (fi7Var == null || yx1Var.t9 == null) {
            return;
        }
        int max = Math.max(0, fi7Var.k.ttl_period - (yx1Var.getConnectionsManager().getCurrentTime() - yx1Var.z5.k.date));
        yx1Var.t9.setSubtext(xo6.a0(null, null, 2131753807, max < 86400 ? cn.h0(max, false, true) : xo6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        cn.h3(yx1Var.u9, 1000L);
    }
}
