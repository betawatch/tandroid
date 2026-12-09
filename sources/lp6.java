// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq6 b;

    public /* synthetic */ lp6(aq6 aq6Var, byte b) {
        this.a = b;
        this.b = aq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        aq6 aq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new qn6(aq6Var, tL_error, b2));
                break;
            default:
                bm.f3(new kp6(aq6Var, tL_error, tLObject, b2));
                break;
        }
    }
}
