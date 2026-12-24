// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class eo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ eo7(bq7 bq7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = bq7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        bq7 bq7Var = this.b;
        switch (b) {
            case 0:
                bq7Var.b(tL_error);
                break;
            default:
                bq7Var.b(tL_error);
                break;
        }
    }
}
