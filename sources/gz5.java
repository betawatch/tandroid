// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz5 b;

    public /* synthetic */ gz5(iz5 iz5Var, byte b) {
        this.a = b;
        this.b = iz5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        iz5 iz5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new pj4(iz5Var, tL_error, tLObject, (byte) 28));
                break;
            default:
                bm.f3(new uj5(iz5Var, tL_error, (byte) 15));
                break;
        }
    }
}
