// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn6 b;

    public /* synthetic */ um6(jn6 jn6Var, byte b) {
        this.a = b;
        this.b = jn6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jn6 jn6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new d96(jn6Var, tL_error, (byte) 26));
                break;
            default:
                gl.d3(new tm6(jn6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
