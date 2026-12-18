// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug7 b;

    public /* synthetic */ av1(noa noaVar, ug7 ug7Var) {
        this.a = (byte) 2;
        this.b = ug7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        ug7 ug7Var = this.b;
        switch (b) {
            case 0:
                ug7Var.q = false;
                break;
            case 1:
                nlc.f(ug7Var);
                break;
            case 2:
                if (ug7Var != null && (message = ug7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                i60 i60Var = (i60) j6c.Y4.remove(ug7Var);
                if (i60Var != null) {
                    i60Var.i = null;
                    break;
                }
                break;
            default:
                v18.f(ug7Var.K1).k(v18.C1, ug7Var);
                break;
        }
    }

    public /* synthetic */ av1(ug7 ug7Var, byte b) {
        this.a = b;
        this.b = ug7Var;
    }
}
