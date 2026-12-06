// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k97 b;

    public /* synthetic */ iu1(vea veaVar, k97 k97Var) {
        this.a = (byte) 2;
        this.b = k97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        k97 k97Var = this.b;
        switch (b) {
            case 0:
                k97Var.q = false;
                break;
            case 1:
                mac.f(k97Var);
                break;
            case 2:
                if (k97Var != null && (message = k97Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                r50 r50Var = (r50) svb.e5.remove(k97Var);
                if (r50Var != null) {
                    r50Var.i = null;
                    break;
                }
                break;
            default:
                yt7.f(k97Var.K1).k(yt7.C1, k97Var);
                break;
        }
    }

    public /* synthetic */ iu1(k97 k97Var, byte b) {
        this.a = b;
        this.b = k97Var;
    }
}
