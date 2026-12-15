// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj4 b;

    public /* synthetic */ pi4(mj4 mj4Var, byte b) {
        this.a = b;
        this.b = mj4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mj4 mj4Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new z24(mj4Var, tLObject, (byte) 28));
                break;
            default:
                mj4Var.getClass();
                bm.f3(new g33(mj4Var, tL_error, tLObject, (byte) 27));
                break;
        }
    }
}
