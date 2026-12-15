// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq6 b;

    public /* synthetic */ hq6(wq6 wq6Var, byte b) {
        this.a = b;
        this.b = wq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        wq6 wq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new oo6(wq6Var, tL_error, b2));
                break;
            default:
                bm.f3(new gq6(wq6Var, tL_error, tLObject, b2));
                break;
        }
    }
}
