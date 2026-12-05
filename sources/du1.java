// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e97 b;

    public /* synthetic */ du1(kea keaVar, e97 e97Var) {
        this.a = (byte) 2;
        this.b = e97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        e97 e97Var = this.b;
        switch (b) {
            case 0:
                e97Var.q = false;
                break;
            case 1:
                gac.f(e97Var);
                break;
            case 2:
                if (e97Var != null && (message = e97Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                m50 m50Var = (m50) lvb.e5.remove(e97Var);
                if (m50Var != null) {
                    m50Var.i = null;
                    break;
                }
                break;
            default:
                rt7.f(e97Var.K1).k(rt7.C1, e97Var);
                break;
        }
    }

    public /* synthetic */ du1(e97 e97Var, byte b) {
        this.a = b;
        this.b = e97Var;
    }
}
