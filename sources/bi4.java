// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi4 b;

    public /* synthetic */ bi4(zi4 zi4Var, byte b) {
        this.a = b;
        this.b = zi4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zi4 zi4Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new di4(zi4Var, tLObject, (byte) 0));
                break;
            default:
                zi4Var.getClass();
                bm.f3(new nx2(zi4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
