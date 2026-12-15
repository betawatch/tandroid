// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa7 b;

    public /* synthetic */ iu1(nga ngaVar, xa7 xa7Var) {
        this.a = (byte) 2;
        this.b = xa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        xa7 xa7Var = this.b;
        switch (b) {
            case 0:
                xa7Var.q = false;
                break;
            case 1:
                tcc.f(xa7Var);
                break;
            case 2:
                if (xa7Var != null && (message = xa7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                x50 x50Var = (x50) vxb.Y4.remove(xa7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    break;
                }
                break;
            default:
                ov7.f(xa7Var.K1).k(ov7.C1, xa7Var);
                break;
        }
    }

    public /* synthetic */ iu1(xa7 xa7Var, byte b) {
        this.a = b;
        this.b = xa7Var;
    }
}
