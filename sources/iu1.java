// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab7 b;

    public /* synthetic */ iu1(qga qgaVar, ab7 ab7Var) {
        this.a = (byte) 2;
        this.b = ab7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                ab7Var.q = false;
                break;
            case 1:
                adc.f(ab7Var);
                break;
            case 2:
                if (ab7Var != null && (message = ab7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                x50 x50Var = (x50) cyb.Y4.remove(ab7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    break;
                }
                break;
            default:
                rv7.f(ab7Var.K1).k(rv7.C1, ab7Var);
                break;
        }
    }

    public /* synthetic */ iu1(ab7 ab7Var, byte b) {
        this.a = b;
        this.b = ab7Var;
    }
}
