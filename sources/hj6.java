// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ hj6(qj6 qj6Var, String str, byte b) {
        this.a = b;
        this.b = qj6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new jj6(qj6Var, tL_error, str, tLObject));
                break;
            default:
                pl.e3(new jj6(qj6Var, tL_error, tLObject, str));
                break;
        }
    }
}
