// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ sm6(in6 in6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = in6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        in6 in6Var = this.b;
        switch (b) {
            case 0:
                in6Var.g0(tLObject, tL_error);
                break;
            default:
                in6Var.getNotificationCenter().d(new sm6(in6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
