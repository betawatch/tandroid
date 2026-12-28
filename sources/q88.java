// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q88 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ q88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                u98Var.getClass();
                nm.h3(new o28((Object) u98Var, (Object) tL_error, (Object) tLObject, (byte) 1));
                break;
            case 1:
                u98Var.getClass();
                nm.h3(new wu7(u98Var, tL_error, (byte) 22));
                break;
            case 2:
                u98Var.getClass();
                nm.h3(new m88(u98Var, (byte) 4));
                break;
            default:
                nm.h3(new wu7(u98Var, tLObject, (byte) 21));
                break;
        }
    }
}
