// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa7 b;

    public /* synthetic */ mu1(qfa qfaVar, pa7 pa7Var) {
        this.a = (byte) 2;
        this.b = pa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        pa7 pa7Var = this.b;
        switch (b) {
            case 0:
                pa7Var.q = false;
                break;
            case 1:
                gbc.f(pa7Var);
                break;
            case 2:
                if (pa7Var != null && (message = pa7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                w50 w50Var = (w50) nwb.e5.remove(pa7Var);
                if (w50Var != null) {
                    w50Var.i = null;
                    break;
                }
                break;
            default:
                dv7.f(pa7Var.K1).k(dv7.C1, pa7Var);
                break;
        }
    }

    public /* synthetic */ mu1(pa7 pa7Var, byte b) {
        this.a = b;
        this.b = pa7Var;
    }
}
