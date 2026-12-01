// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh4 b;

    public /* synthetic */ og4(mh4 mh4Var, byte b) {
        this.a = b;
        this.b = mh4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mh4 mh4Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new i14(mh4Var, tLObject, (byte) 27));
                break;
            default:
                mh4Var.getClass();
                gl.d3(new kw2(mh4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
