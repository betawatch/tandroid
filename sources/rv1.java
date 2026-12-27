// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh7 b;

    public /* synthetic */ rv1(wpa wpaVar, vh7 vh7Var) {
        this.a = (byte) 2;
        this.b = vh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        vh7 vh7Var = this.b;
        switch (b) {
            case 0:
                vh7Var.q = false;
                break;
            case 1:
                v6e.f(vh7Var);
                break;
            case 2:
                if (vh7Var != null && (message = vh7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                g70 g70Var = (g70) ord.Y4.remove(vh7Var);
                if (g70Var != null) {
                    g70Var.i = null;
                    break;
                }
                break;
            default:
                e38.f(vh7Var.K1).k(e38.C1, vh7Var);
                break;
        }
    }

    public /* synthetic */ rv1(vh7 vh7Var, byte b) {
        this.a = b;
        this.b = vh7Var;
    }
}
