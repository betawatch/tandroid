// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii1 b;

    public /* synthetic */ bi1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ii1 ii1Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new a31(ii1Var, tLObject, (byte) 26));
                break;
            case 1:
                gl.d3(new a31(ii1Var, tL_error, (byte) 25));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(new zh1(ii1Var, (byte) 3));
                    break;
                }
                break;
            default:
                gl.d3(new tu0(ii1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}
