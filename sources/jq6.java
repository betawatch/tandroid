// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq6 b;

    public /* synthetic */ jq6(yq6 yq6Var, byte b) {
        this.a = b;
        this.b = yq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        yq6 yq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new qo6(yq6Var, tL_error, b2));
                break;
            default:
                bm.f3(new iq6(yq6Var, tL_error, tLObject, b2));
                break;
        }
    }
}
