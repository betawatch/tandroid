// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s87 b;

    public /* synthetic */ du1(cda cdaVar, s87 s87Var) {
        this.a = (byte) 2;
        this.b = s87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                s87Var.q = false;
                break;
            case 1:
                r8c.f(s87Var);
                break;
            case 2:
                if (s87Var != null && (message = s87Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                l50 l50Var = (l50) wtb.e5.remove(s87Var);
                if (l50Var != null) {
                    l50Var.i = null;
                    break;
                }
                break;
            default:
                ds7.f(s87Var.K1).k(ds7.A1, s87Var);
                break;
        }
    }

    public /* synthetic */ du1(s87 s87Var, byte b) {
        this.a = b;
        this.b = s87Var;
    }
}
