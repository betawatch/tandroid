// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k88 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r98 b;

    public /* synthetic */ k88(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                r98 r98Var2 = this.b;
                r98Var2.getClass();
                bm.f3(new fj7(r98Var2, tL_error, tLObject, false, (byte) 26));
                break;
            case 1:
                r98Var.getClass();
                bm.f3(new g28(r98Var, tL_error, (byte) 10));
                break;
            case 2:
                r98Var.getClass();
                bm.f3(new g88(r98Var, (byte) 5));
                break;
            default:
                bm.f3(new g28(r98Var, tLObject, (byte) 9));
                break;
        }
    }
}
