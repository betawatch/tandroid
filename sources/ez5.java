// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz5 b;

    public /* synthetic */ ez5(gz5 gz5Var, byte b) {
        this.a = b;
        this.b = gz5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gz5 gz5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new pj4(gz5Var, tL_error, tLObject, (byte) 28));
                break;
            default:
                bm.f3(new sj5(gz5Var, tL_error, (byte) 15));
                break;
        }
    }
}
