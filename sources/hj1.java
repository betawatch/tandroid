// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj1 b;

    public /* synthetic */ hj1(pj1 pj1Var, byte b) {
        this.a = b;
        this.b = pj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pj1 pj1Var = this.b;
        switch (b) {
            case 0:
                am.f3(new i41(pj1Var, tLObject, (byte) 27));
                break;
            case 1:
                am.f3(new i41(pj1Var, tL_error, (byte) 26));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    am.f3(new gj1(pj1Var, (byte) 5));
                    break;
                }
                break;
            default:
                am.f3(new xw0(pj1Var, tL_error, tLObject, (byte) 19));
                break;
        }
    }
}
