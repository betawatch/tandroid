// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qi6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ pi6(qi6 qi6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = qi6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new mi6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                gl.d3(new mi6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
