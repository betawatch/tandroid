// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dm6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ cm6(dm6 dm6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = dm6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new zl6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                bm.f3(new zl6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
