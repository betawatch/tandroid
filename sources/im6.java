// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ im6(rm6 rm6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = rm6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                rm6 rm6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        bm.f3(new g76(rm6Var, tL_error, (byte) 24));
                        break;
                    }
                } else {
                    bm.f3(new ry5(rm6Var, this.c, tLObject, (byte) 27));
                    break;
                }
                break;
            default:
                bm.f3(new tb5(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
