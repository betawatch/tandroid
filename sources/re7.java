// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class re7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ re7(lg7 lg7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lg7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        lg7 lg7Var = this.b;
        switch (b) {
            case 0:
                lg7Var.b(tL_error);
                break;
            default:
                lg7Var.b(tL_error);
                break;
        }
    }
}
