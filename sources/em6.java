// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ em6(fm6 fm6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = fm6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new bm6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                bm.f3(new bm6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
