// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ao7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ ao7(wp7 wp7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                wp7Var.b(tL_error);
                break;
            default:
                wp7Var.b(tL_error);
                break;
        }
    }
}
