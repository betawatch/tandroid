// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ cf7(xi7 xi7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.D(j, tL_error.text);
                dv7.f(xi7Var.currentAccount).k(dv7.J5, Long.valueOf(j));
                break;
            default:
                xi7Var.D(j, tL_error.text);
                xi7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
