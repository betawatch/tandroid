// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class rc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ rc7(ke7 ke7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ke7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ke7 ke7Var = this.b;
        switch (b) {
            case 0:
                ke7Var.b(tL_error);
                break;
            default:
                ke7Var.b(tL_error);
                break;
        }
    }
}
