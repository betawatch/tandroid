// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq7 b;

    public /* synthetic */ cq7(wq7 wq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new rp7(wq7Var, tLObject, (byte) 3));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    wq7Var.getClass();
                    break;
                } else {
                    wq7Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
