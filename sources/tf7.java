// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class tf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ tf7(oj7 oj7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                oj7Var.D(j, tL_error.text);
                uv7.f(oj7Var.currentAccount).k(uv7.J5, Long.valueOf(j));
                break;
            default:
                oj7Var.D(j, tL_error.text);
                oj7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
