// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz5 b;

    public /* synthetic */ dz5(fz5 fz5Var, byte b) {
        this.a = b;
        this.b = fz5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fz5 fz5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new oj4(fz5Var, tL_error, tLObject, (byte) 28));
                break;
            default:
                bm.f3(new rj5(fz5Var, tL_error, (byte) 15));
                break;
        }
    }
}
