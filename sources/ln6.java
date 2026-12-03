// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bo6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ ln6(bo6 bo6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = bo6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        bo6 bo6Var = this.b;
        switch (b) {
            case 0:
                bo6Var.g0(tLObject, tL_error);
                break;
            default:
                bo6Var.getNotificationCenter().d(new ln6(bo6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
