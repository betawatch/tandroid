// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class te7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ te7(mg7 mg7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = mg7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        mg7 mg7Var = this.b;
        switch (b) {
            case 0:
                mg7Var.b(tL_error);
                break;
            default:
                mg7Var.b(tL_error);
                break;
        }
    }
}
