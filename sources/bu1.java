// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc7 b;

    public /* synthetic */ bu1(pia piaVar, fc7 fc7Var) {
        this.a = (byte) 2;
        this.b = fc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        fc7 fc7Var = this.b;
        switch (b) {
            case 0:
                fc7Var.q = false;
                break;
            case 1:
                tfc.f(fc7Var);
                break;
            case 2:
                if (fc7Var != null && (message = fc7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                x50 x50Var = (x50) p0c.Y4.remove(fc7Var);
                if (x50Var != null) {
                    x50Var.i = null;
                    break;
                }
                break;
            default:
                xw7.f(fc7Var.K1).k(xw7.C1, fc7Var);
                break;
        }
    }

    public /* synthetic */ bu1(fc7 fc7Var, byte b) {
        this.a = b;
        this.b = fc7Var;
    }
}
