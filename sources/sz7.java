// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o08 b;

    public /* synthetic */ sz7(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new wq7(o08Var, tLObject, (byte) 21));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    o08Var.getClass();
                    break;
                } else {
                    o08Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
