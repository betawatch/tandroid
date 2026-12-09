// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ kp6(aq6 aq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = aq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        aq6 aq6Var = this.b;
        switch (b) {
            case 0:
                aq6Var.g0(tLObject, tL_error);
                break;
            default:
                aq6Var.getNotificationCenter().d(new kp6(aq6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
