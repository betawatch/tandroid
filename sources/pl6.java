// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pl6(yl6 yl6Var, String str, byte b) {
        this.a = b;
        this.b = yl6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        yl6 yl6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new rl6(yl6Var, tL_error, str, tLObject));
                break;
            default:
                bm.f3(new rl6(yl6Var, tL_error, tLObject, str));
                break;
        }
    }
}
