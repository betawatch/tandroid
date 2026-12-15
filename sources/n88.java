// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n88 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ n88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                u98 u98Var2 = this.b;
                u98Var2.getClass();
                bm.f3(new ij7(u98Var2, tL_error, tLObject, false, (byte) 26));
                break;
            case 1:
                u98Var.getClass();
                bm.f3(new k28(u98Var, tL_error, (byte) 10));
                break;
            case 2:
                u98Var.getClass();
                bm.f3(new j88(u98Var, (byte) 5));
                break;
            default:
                bm.f3(new k28(u98Var, tLObject, (byte) 9));
                break;
        }
    }
}
