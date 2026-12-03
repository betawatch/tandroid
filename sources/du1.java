// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class du1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t87 b;

    public /* synthetic */ du1(dda ddaVar, t87 t87Var) {
        this.a = (byte) 2;
        this.b = t87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        t87 t87Var = this.b;
        switch (b) {
            case 0:
                t87Var.q = false;
                break;
            case 1:
                s8c.f(t87Var);
                break;
            case 2:
                if (t87Var != null && (message = t87Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                l50 l50Var = (l50) xtb.e5.remove(t87Var);
                if (l50Var != null) {
                    l50Var.i = null;
                    break;
                }
                break;
            default:
                es7.f(t87Var.K1).k(es7.A1, t87Var);
                break;
        }
    }

    public /* synthetic */ du1(t87 t87Var, byte b) {
        this.a = b;
        this.b = t87Var;
    }
}
