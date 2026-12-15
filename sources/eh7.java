// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class eh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ eh7(xi7 xi7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.b(tL_error);
                break;
            default:
                xi7Var.b(tL_error);
                break;
        }
    }
}
