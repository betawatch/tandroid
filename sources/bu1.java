// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s67 b;

    public /* synthetic */ bu1(jaa jaaVar, s67 s67Var) {
        this.a = (byte) 2;
        this.b = s67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        s67 s67Var = this.b;
        switch (b) {
            case 0:
                s67Var.q = false;
                break;
            case 1:
                if (v5c.l(s67Var)) {
                    v5c.A(s67Var, false, null);
                    break;
                }
                break;
            case 2:
                if (s67Var != null && (message = s67Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                o50 o50Var = (o50) brb.e5.remove(s67Var);
                if (o50Var != null) {
                    o50Var.i = null;
                    break;
                }
                break;
            default:
                op7.f(s67Var.K1).k(op7.A1, s67Var);
                break;
        }
    }

    public /* synthetic */ bu1(s67 s67Var, byte b) {
        this.a = b;
        this.b = s67Var;
    }
}
