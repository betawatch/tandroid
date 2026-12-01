// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx0 b;

    public /* synthetic */ cx0(dx0 dx0Var, byte b) {
        this.a = b;
        this.b = dx0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        dx0 dx0Var = this.b;
        switch (b) {
            case 0:
                ix0 ix0Var = dx0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    fg7.s1(ix0Var.I).Y3((TLRPC.TL_updates) tLObject, false);
                }
                gl.d3(new hw0(ix0Var, (byte) 16));
                break;
            default:
                gl.d3(new fv0(dx0Var, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
