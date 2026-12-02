// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;

    public /* synthetic */ dq7(xq7 xq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new sp7(xq7Var, tLObject, (byte) 3));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    xq7Var.getClass();
                    break;
                } else {
                    xq7Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
