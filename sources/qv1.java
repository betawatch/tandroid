// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh7 b;

    public /* synthetic */ qv1(xoa xoaVar, hh7 hh7Var) {
        this.a = (byte) 2;
        this.b = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        hh7 hh7Var = this.b;
        switch (b) {
            case 0:
                hh7Var.q = false;
                break;
            case 1:
                j5e.f(hh7Var);
                break;
            case 2:
                if (hh7Var != null && (message = hh7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                g70 g70Var = (g70) fqd.Y4.remove(hh7Var);
                if (g70Var != null) {
                    g70Var.i = null;
                    break;
                }
                break;
            default:
                q28.f(hh7Var.K1).k(q28.C1, hh7Var);
                break;
        }
    }

    public /* synthetic */ qv1(hh7 hh7Var, byte b) {
        this.a = b;
        this.b = hh7Var;
    }
}
