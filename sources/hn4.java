// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo4 b;

    public /* synthetic */ hn4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new jn4(eo4Var, tLObject, (byte) 2));
                break;
            default:
                eo4Var.getClass();
                cn.g3(new v33(eo4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
