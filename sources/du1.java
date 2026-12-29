// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class du1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc7 b;

    public /* synthetic */ du1(oha ohaVar, dc7 dc7Var) {
        this.a = (byte) 2;
        this.b = dc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                dc7Var.q = false;
                break;
            case 1:
                a1f.f(dc7Var);
                break;
            case 2:
                if (dc7Var != null && (message = dc7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                r60 r60Var = (r60) yle.Y4.remove(dc7Var);
                if (r60Var != null) {
                    r60Var.i = null;
                    break;
                }
                break;
            default:
                ex7.f(dc7Var.K1).k(ex7.C1, dc7Var);
                break;
        }
    }

    public /* synthetic */ du1(dc7 dc7Var, byte b) {
        this.a = b;
        this.b = dc7Var;
    }
}
