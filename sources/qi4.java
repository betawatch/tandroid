// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj4 b;

    public /* synthetic */ qi4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new a34(nj4Var, tLObject, (byte) 28));
                break;
            default:
                nj4Var.getClass();
                bm.f3(new g33(nj4Var, tL_error, tLObject, (byte) 27));
                break;
        }
    }
}
