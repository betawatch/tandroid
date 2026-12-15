// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ rl6(am6 am6Var, String str, byte b) {
        this.a = b;
        this.b = am6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        am6 am6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new tl6(am6Var, tL_error, str, tLObject));
                break;
            default:
                bm.f3(new tl6(am6Var, tL_error, tLObject, str));
                break;
        }
    }
}
