// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri4 b;

    public /* synthetic */ th4(ri4 ri4Var, byte b) {
        this.a = b;
        this.b = ri4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 29;
        ri4 ri4Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new d24(ri4Var, tLObject, (byte) 29));
                break;
            default:
                ri4Var.getClass();
                pl.e3(new dx2(ri4Var, tL_error, tLObject, b2));
                break;
        }
    }
}
