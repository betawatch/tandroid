// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ bm6(cm6 cm6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = cm6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new yl6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                bm.f3(new yl6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
