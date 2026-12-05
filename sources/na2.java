// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua2 b;

    public /* synthetic */ na2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new no1(ua2Var, tL_error, tLObject, (byte) 16));
                break;
            case 1:
                pl.e3(new pa2(ua2Var, (byte) 1));
                break;
            default:
                ua2Var.getClass();
                pl.e3(new pa2(ua2Var, (byte) 4));
                break;
        }
    }
}
