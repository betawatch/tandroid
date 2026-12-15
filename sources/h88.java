// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h88 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o98 b;

    public /* synthetic */ h88(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                o98 o98Var2 = this.b;
                o98Var2.getClass();
                bm.f3(new cj7(o98Var2, tL_error, tLObject, false, (byte) 26));
                break;
            case 1:
                o98Var.getClass();
                bm.f3(new p48(o98Var, tL_error, (byte) 9));
                break;
            case 2:
                o98Var.getClass();
                bm.f3(new d88(o98Var, (byte) 5));
                break;
            default:
                bm.f3(new p48(o98Var, tLObject, (byte) 8));
                break;
        }
    }
}
