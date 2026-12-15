// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq6 b;

    public /* synthetic */ gq6(vq6 vq6Var, byte b) {
        this.a = b;
        this.b = vq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 1;
        vq6 vq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new no6(vq6Var, tL_error, b2));
                break;
            default:
                bm.f3(new fq6(vq6Var, tL_error, tLObject, b2));
                break;
        }
    }
}
