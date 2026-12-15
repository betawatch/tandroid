// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ dh7(wi7 wi7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wi7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        wi7 wi7Var = this.b;
        switch (b) {
            case 0:
                wi7Var.b(tL_error);
                break;
            default:
                wi7Var.b(tL_error);
                break;
        }
    }
}
