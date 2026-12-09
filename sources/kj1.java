// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj1 b;

    public /* synthetic */ kj1(rj1 rj1Var, byte b) {
        this.a = b;
        this.b = rj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rj1 rj1Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new i41(rj1Var, tLObject, (byte) 27));
                break;
            case 1:
                bm.f3(new i41(rj1Var, tL_error, (byte) 26));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(new ij1(rj1Var, (byte) 3));
                    break;
                }
                break;
            default:
                bm.f3(new cw0(rj1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}
