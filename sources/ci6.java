// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ci6(li6 li6Var, String str, byte b) {
        this.a = b;
        this.b = li6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        li6 li6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ei6(li6Var, tL_error, str, tLObject));
                break;
            default:
                gl.d3(new ei6(li6Var, tL_error, tLObject, str));
                break;
        }
    }
}
