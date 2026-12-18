// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class il7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ il7(ep7 ep7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.D(j, tL_error.text);
                v18.f(ep7Var.currentAccount).k(v18.J5, Long.valueOf(j));
                break;
            default:
                ep7Var.D(j, tL_error.text);
                ep7Var.q1.remove(Long.valueOf(j));
                break;
        }
    }
}
