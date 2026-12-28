// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab2 b;

    public /* synthetic */ ra2(ab2 ab2Var, byte b) {
        this.a = b;
        this.b = ab2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ab2 ab2Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new up1(ab2Var, tL_error, tLObject, (byte) 14));
                break;
            case 1:
                nm.h3(new ta2(ab2Var, (byte) 2));
                break;
            default:
                ab2Var.getClass();
                nm.h3(new ta2(ab2Var, (byte) 3));
                break;
        }
    }
}
