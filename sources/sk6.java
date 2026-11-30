// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl6 b;

    public /* synthetic */ sk6(hl6 hl6Var, byte b) {
        this.a = b;
        this.b = hl6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hl6 hl6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new c76(hl6Var, tL_error, (byte) 26));
                break;
            default:
                gl.d3(new rk6(hl6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
