// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k08 b;

    public /* synthetic */ oz7(k08 k08Var, byte b) {
        this.a = b;
        this.b = k08Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        k08 k08Var = this.b;
        switch (b) {
            case 0:
                an.h3(new qq7(k08Var, tLObject, (byte) 21));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    k08Var.getClass();
                    break;
                } else {
                    k08Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
