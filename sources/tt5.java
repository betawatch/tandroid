// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt5 b;

    public /* synthetic */ tt5(vt5 vt5Var, byte b) {
        this.a = b;
        this.b = vt5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vt5 vt5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new lt5(vt5Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                gl.d3(new sh5(vt5Var, tL_error, (byte) 11));
                break;
        }
    }
}
