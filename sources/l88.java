// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l88 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s98 b;

    public /* synthetic */ l88(s98 s98Var, byte b) {
        this.a = b;
        this.b = s98Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        s98 s98Var = this.b;
        switch (b) {
            case 0:
                s98 s98Var2 = this.b;
                s98Var2.getClass();
                bm.f3(new gj7(s98Var2, tL_error, tLObject, false, (byte) 26));
                break;
            case 1:
                s98Var.getClass();
                bm.f3(new h28(s98Var, tL_error, (byte) 10));
                break;
            case 2:
                s98Var.getClass();
                bm.f3(new h88(s98Var, (byte) 5));
                break;
            default:
                bm.f3(new h28(s98Var, tLObject, (byte) 9));
                break;
        }
    }
}
