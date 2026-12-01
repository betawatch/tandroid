// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z77 b;

    public /* synthetic */ qt1(oca ocaVar, z77 z77Var) {
        this.a = (byte) 2;
        this.b = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        z77 z77Var = this.b;
        switch (b) {
            case 0:
                z77Var.q = false;
                break;
            case 1:
                z7c.f(z77Var);
                break;
            case 2:
                if (z77Var != null && (message = z77Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                y40 y40Var = (y40) etb.e5.remove(z77Var);
                if (y40Var != null) {
                    y40Var.i = null;
                    break;
                }
                break;
            default:
                or7.f(z77Var.K1).k(or7.A1, z77Var);
                break;
        }
    }

    public /* synthetic */ qt1(z77 z77Var, byte b) {
        this.a = b;
        this.b = z77Var;
    }
}
