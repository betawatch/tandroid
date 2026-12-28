// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class kf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ kf7(gj7 gj7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7Var.D(j, tL_error.text);
                yv7.f(gj7Var.currentAccount).k(yv7.N5, Long.valueOf(j));
                break;
            default:
                gj7Var.D(j, tL_error.text);
                gj7Var.q1.remove(Long.valueOf(j));
                break;
        }
    }
}
