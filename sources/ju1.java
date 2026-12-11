// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca7 b;

    public /* synthetic */ ju1(ifa ifaVar, ca7 ca7Var) {
        this.a = (byte) 2;
        this.b = ca7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        ca7 ca7Var = this.b;
        switch (b) {
            case 0:
                ca7Var.q = false;
                break;
            case 1:
                abc.f(ca7Var);
                break;
            case 2:
                if (ca7Var != null && (message = ca7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                w50 w50Var = (w50) jwb.e5.remove(ca7Var);
                if (w50Var != null) {
                    w50Var.i = null;
                    break;
                }
                break;
            default:
                ru7.f(ca7Var.K1).k(ru7.C1, ca7Var);
                break;
        }
    }

    public /* synthetic */ ju1(ca7 ca7Var, byte b) {
        this.a = b;
        this.b = ca7Var;
    }
}
