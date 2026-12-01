// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a87 b;

    public /* synthetic */ qt1(nca ncaVar, a87 a87Var) {
        this.a = (byte) 2;
        this.b = a87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        a87 a87Var = this.b;
        switch (b) {
            case 0:
                a87Var.q = false;
                break;
            case 1:
                x7c.f(a87Var);
                break;
            case 2:
                if (a87Var != null && (message = a87Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                y40 y40Var = (y40) ctb.e5.remove(a87Var);
                if (y40Var != null) {
                    y40Var.i = null;
                    break;
                }
                break;
            default:
                nr7.f(a87Var.K1).k(nr7.A1, a87Var);
                break;
        }
    }

    public /* synthetic */ qt1(a87 a87Var, byte b) {
        this.a = b;
        this.b = a87Var;
    }
}
