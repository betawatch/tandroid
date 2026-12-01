// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv5 b;

    public /* synthetic */ uv5(xv5 xv5Var, byte b) {
        this.a = b;
        this.b = xv5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xv5 xv5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new vv5(xv5Var, tL_error, tLObject, (byte) 0));
                break;
            default:
                gl.d3(new uj5(xv5Var, tL_error, (byte) 11));
                break;
        }
    }
}
