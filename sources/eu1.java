// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u87 b;

    public /* synthetic */ eu1(dda ddaVar, u87 u87Var) {
        this.a = (byte) 2;
        this.b = u87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        u87 u87Var = this.b;
        switch (b) {
            case 0:
                u87Var.q = false;
                break;
            case 1:
                s8c.f(u87Var);
                break;
            case 2:
                if (u87Var != null && (message = u87Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                m50 m50Var = (m50) wtb.e5.remove(u87Var);
                if (m50Var != null) {
                    m50Var.i = null;
                    break;
                }
                break;
            default:
                es7.f(u87Var.K1).k(es7.A1, u87Var);
                break;
        }
    }

    public /* synthetic */ eu1(u87 u87Var, byte b) {
        this.a = b;
        this.b = u87Var;
    }
}
