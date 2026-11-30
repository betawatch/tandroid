// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn7 b;

    public /* synthetic */ in7(zn7 zn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new an7(zn7Var, tLObject, (byte) 2));
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    zn7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
