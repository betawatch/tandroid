// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g08 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c18 b;

    public /* synthetic */ g08(c18 c18Var, byte b) {
        this.a = b;
        this.b = c18Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ar7(c18Var, tLObject, (byte) 22));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    c18Var.getClass();
                    break;
                } else {
                    c18Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
