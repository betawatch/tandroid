// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class id7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ id7(ah7 ah7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.D(j, tL_error.text);
                es7.f(ah7Var.currentAccount).k(es7.H5, Long.valueOf(j));
                break;
            default:
                ah7Var.D(j, tL_error.text);
                ah7Var.n1.remove(Long.valueOf(j));
                break;
        }
    }
}
