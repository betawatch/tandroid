// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f68 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k78 b;

    public /* synthetic */ f68(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                k78Var.getClass();
                pl.e3(new wh7((Object) k78Var, (Object) tL_error, (Object) tLObject, (byte) 23));
                break;
            case 1:
                k78Var.getClass();
                pl.e3(new s38(k78Var, tL_error, (byte) 7));
                break;
            case 2:
                k78Var.getClass();
                pl.e3(new b68(k78Var, (byte) 5));
                break;
            default:
                pl.e3(new s38(k78Var, tLObject, (byte) 6));
                break;
        }
    }
}
