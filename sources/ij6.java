// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ ij6(jj6 jj6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = jj6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ol.d3(new fj6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                ol.d3(new fj6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
