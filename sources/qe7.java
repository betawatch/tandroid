// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class qe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ qe7(kg7 kg7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = kg7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        kg7 kg7Var = this.b;
        switch (b) {
            case 0:
                kg7Var.b(tL_error);
                break;
            default:
                kg7Var.b(tL_error);
                break;
        }
    }
}
