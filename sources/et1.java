// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class et1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a77 b;

    public /* synthetic */ et1(kba kbaVar, a77 a77Var) {
        this.a = (byte) 2;
        this.b = a77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        a77 a77Var = this.b;
        switch (b) {
            case 0:
                a77Var.q = false;
                break;
            case 1:
                s6c.f(a77Var);
                break;
            case 2:
                if (a77Var != null && (message = a77Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                o40 o40Var = (o40) xrb.e5.remove(a77Var);
                if (o40Var != null) {
                    o40Var.i = null;
                    break;
                }
                break;
            default:
                lq7.f(a77Var.K1).k(lq7.A1, a77Var);
                break;
        }
    }

    public /* synthetic */ et1(a77 a77Var, byte b) {
        this.a = b;
        this.b = a77Var;
    }
}
