// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk4 b;

    public /* synthetic */ kj4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new mj4(hk4Var, tLObject, (byte) 2));
                break;
            default:
                hk4Var.getClass();
                nm.h3(new u03(hk4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
