// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ iq6(yq6 yq6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = yq6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        yq6 yq6Var = this.b;
        switch (b) {
            case 0:
                yq6Var.h0(tLObject, tL_error);
                break;
            default:
                yq6Var.getNotificationCenter().d(new iq6(yq6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
