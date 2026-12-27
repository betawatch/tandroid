// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class nm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ nm7(kq7 kq7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.D(j, tL_error.text);
                e38.f(kq7Var.currentAccount).k(e38.N5, Long.valueOf(j));
                break;
            default:
                kq7Var.D(j, tL_error.text);
                kq7Var.q1.remove(Long.valueOf(j));
                break;
        }
    }
}
