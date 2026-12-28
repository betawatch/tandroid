// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ qq6(xq6 xq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = xq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        xq6 xq6Var = this.b;
        switch (b) {
            case 0:
                xq6Var.getNotificationCenter().d(new qq6(xq6Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                xq6Var.o0(tLObject, tL_error);
                break;
        }
    }
}
