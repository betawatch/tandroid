// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;

    public /* synthetic */ ts7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new il7(pt7Var, tLObject, (byte) 10));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    pt7Var.getClass();
                    break;
                } else {
                    pt7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
