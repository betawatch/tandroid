// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class df7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ df7(wg7 wg7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wg7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        wg7 wg7Var = this.b;
        switch (b) {
            case 0:
                wg7Var.b(tL_error);
                break;
            default:
                wg7Var.b(tL_error);
                break;
        }
    }
}
