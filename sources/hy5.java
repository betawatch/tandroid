// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy5 b;

    public /* synthetic */ hy5(jy5 jy5Var, byte b) {
        this.a = b;
        this.b = jy5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jy5 jy5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ii4(jy5Var, tL_error, tLObject, (byte) 29));
                break;
            default:
                bm.f3(new ui5(jy5Var, tL_error, (byte) 16));
                break;
        }
    }
}
