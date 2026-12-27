// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c08 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;

    public /* synthetic */ c08(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                an.h3(new vq7(y08Var, tLObject, (byte) 22));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    y08Var.getClass();
                    break;
                } else {
                    y08Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
