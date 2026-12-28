// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa7 b;

    public /* synthetic */ cu1(vfa vfaVar, xa7 xa7Var) {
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
                xxe.f(xa7Var);
                break;
            case 2:
                if (xa7Var != null && (message = xa7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                r60 r60Var = (r60) aje.Y4.remove(xa7Var);
                if (r60Var != null) {
                    r60Var.i = null;
                    break;
                }
                break;
            default:
                yv7.f(xa7Var.K1).k(yv7.C1, xa7Var);
                break;
        }
    }

    public /* synthetic */ cu1(xa7 xa7Var, byte b) {
        this.a = b;
        this.b = xa7Var;
    }
}
