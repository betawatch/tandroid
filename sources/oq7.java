// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lr7 b;

    public /* synthetic */ oq7(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new mj7(lr7Var, tLObject, (byte) 7));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    lr7Var.getClass();
                    break;
                } else {
                    lr7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
