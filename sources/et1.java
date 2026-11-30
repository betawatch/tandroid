// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class et1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y57 b;

    public /* synthetic */ et1(eaa eaaVar, y57 y57Var) {
        this.a = (byte) 2;
        this.b = y57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        y57 y57Var = this.b;
        switch (b) {
            case 0:
                y57Var.q = false;
                break;
            case 1:
                if (l5c.l(y57Var)) {
                    l5c.A(y57Var, false, null);
                    break;
                }
                break;
            case 2:
                if (y57Var != null && (message = y57Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                o40 o40Var = (o40) pqb.e5.remove(y57Var);
                if (o40Var != null) {
                    o40Var.i = null;
                    break;
                }
                break;
            default:
                ep7.f(y57Var.K1).k(ep7.A1, y57Var);
                break;
        }
    }

    public /* synthetic */ et1(y57 y57Var, byte b) {
        this.a = b;
        this.b = y57Var;
    }
}
