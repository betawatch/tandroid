// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb7 b;

    public /* synthetic */ iu1(rga rgaVar, bb7 bb7Var) {
        this.a = (byte) 2;
        this.b = bb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        bb7 bb7Var = this.b;
        switch (b) {
            case 0:
                bb7Var.q = false;
                break;
            case 1:
                cdc.f(bb7Var);
                break;
            case 2:
                if (bb7Var != null && (message = bb7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                x50 x50Var = (x50) eyb.Y4.remove(bb7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    break;
                }
                break;
            default:
                sv7.f(bb7Var.K1).k(sv7.C1, bb7Var);
                break;
        }
    }

    public /* synthetic */ iu1(bb7 bb7Var, byte b) {
        this.a = b;
        this.b = bb7Var;
    }
}
