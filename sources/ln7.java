// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ln7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ ln7(ip7 ip7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ip7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ip7 ip7Var = this.b;
        switch (b) {
            case 0:
                ip7Var.b(tL_error);
                break;
            default:
                ip7Var.b(tL_error);
                break;
        }
    }
}
