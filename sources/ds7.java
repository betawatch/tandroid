// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs7 b;

    public /* synthetic */ ds7(zs7 zs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new sk7(zs7Var, tLObject, (byte) 10));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    zs7Var.getClass();
                    break;
                } else {
                    zs7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
