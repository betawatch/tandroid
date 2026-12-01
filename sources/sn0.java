// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;
    public final /* synthetic */ shc c;

    public /* synthetic */ sn0(shc shcVar, shc shcVar2, byte b) {
        this.a = b;
        this.b = shcVar;
        this.c = shcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new hv6(tL_error, this.b, this.c));
                break;
            default:
                gl.d3(new yc7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
