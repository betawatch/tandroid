// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u18 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z28 b;

    public /* synthetic */ u18(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        z28 z28Var = this.b;
        switch (b) {
            case 0:
                z28Var.getClass();
                gl.d3(new oe7((Object) z28Var, (Object) tL_error, (Object) tLObject, (byte) 22));
                break;
            case 1:
                z28Var.getClass();
                gl.d3(new an7(z28Var, tL_error, (byte) 26));
                break;
            case 2:
                z28Var.getClass();
                gl.d3(new q18(z28Var, (byte) 5));
                break;
            default:
                gl.d3(new an7(z28Var, tLObject, (byte) 25));
                break;
        }
    }
}
