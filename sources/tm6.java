// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in6 b;

    public /* synthetic */ tm6(in6 in6Var, byte b) {
        this.a = b;
        this.b = in6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        in6 in6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new c96(in6Var, tL_error, (byte) 26));
                break;
            default:
                gl.d3(new sm6(in6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
