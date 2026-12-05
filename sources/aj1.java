// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj1 b;

    public /* synthetic */ aj1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new y31(hj1Var, tLObject, (byte) 26));
                break;
            case 1:
                pl.e3(new y31(hj1Var, tL_error, (byte) 25));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pl.e3(new yi1(hj1Var, (byte) 3));
                    break;
                }
                break;
            default:
                pl.e3(new sv0(hj1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}
