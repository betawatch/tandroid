// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ uj6(vj6 vj6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = vj6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                pl.e3(new rj6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                pl.e3(new rj6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
