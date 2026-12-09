// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r78 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w88 b;

    public /* synthetic */ r78(w88 w88Var, byte b) {
        this.a = b;
        this.b = w88Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        w88 w88Var = this.b;
        switch (b) {
            case 0:
                w88Var.getClass();
                bm.f3(new sj7(w88Var, tL_error, tLObject, (byte) 22));
                break;
            case 1:
                w88Var.getClass();
                bm.f3(new y38(w88Var, tL_error, (byte) 9));
                break;
            case 2:
                w88Var.getClass();
                bm.f3(new n78(w88Var, (byte) 5));
                break;
            default:
                bm.f3(new y38(w88Var, tLObject, (byte) 8));
                break;
        }
    }
}
