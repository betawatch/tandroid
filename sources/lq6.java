// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq6 b;

    public /* synthetic */ lq6(xq6 xq6Var, byte b) {
        this.a = b;
        this.b = xq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xq6 xq6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new vm6((Object) xq6Var, (Object) tL_error, (byte) 10));
                break;
            default:
                nm.h3(new qq6(xq6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
