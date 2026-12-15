// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj1 b;

    public /* synthetic */ kj1(sj1 sj1Var, byte b) {
        this.a = b;
        this.b = sj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sj1 sj1Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new i41(sj1Var, tLObject, (byte) 27));
                break;
            case 1:
                bm.f3(new i41(sj1Var, tL_error, (byte) 26));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(new jj1(sj1Var, (byte) 5));
                    break;
                }
                break;
            default:
                bm.f3(new xw0(sj1Var, tL_error, tLObject, (byte) 19));
                break;
        }
    }
}
