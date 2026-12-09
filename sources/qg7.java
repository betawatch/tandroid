// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ qg7(ji7 ji7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ji7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ji7 ji7Var = this.b;
        switch (b) {
            case 0:
                ji7Var.b(tL_error);
                break;
            default:
                ji7Var.b(tL_error);
                break;
        }
    }
}
