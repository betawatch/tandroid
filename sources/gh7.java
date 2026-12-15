// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class gh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ gh7(zi7 zi7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = zi7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        zi7 zi7Var = this.b;
        switch (b) {
            case 0:
                zi7Var.b(tL_error);
                break;
            default:
                zi7Var.b(tL_error);
                break;
        }
    }
}
