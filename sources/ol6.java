// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ol6(xl6 xl6Var, String str, byte b) {
        this.a = b;
        this.b = xl6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        xl6 xl6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ql6(xl6Var, tL_error, str, tLObject));
                break;
            default:
                bm.f3(new ql6(xl6Var, tL_error, tLObject, str));
                break;
        }
    }
}
