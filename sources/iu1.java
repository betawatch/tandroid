// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db7 b;

    public /* synthetic */ iu1(tga tgaVar, db7 db7Var) {
        this.a = (byte) 2;
        this.b = db7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        db7 db7Var = this.b;
        switch (b) {
            case 0:
                db7Var.q = false;
                break;
            case 1:
                edc.f(db7Var);
                break;
            case 2:
                if (db7Var != null && (message = db7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                x50 x50Var = (x50) gyb.Y4.remove(db7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    break;
                }
                break;
            default:
                uv7.f(db7Var.K1).k(uv7.C1, db7Var);
                break;
        }
    }

    public /* synthetic */ iu1(db7 db7Var, byte b) {
        this.a = b;
        this.b = db7Var;
    }
}
