// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class bq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq6 b;

    public /* synthetic */ bq6(jq6 jq6Var, byte b) {
        this.a = b;
        this.b = jq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jq6 jq6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    jq6Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    jq6Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof mjc)) {
                    jq6Var.getClass();
                    break;
                } else {
                    mjc mjcVar = (mjc) tLObject;
                    jq6Var.getMessagesController().d4(mjcVar.pts, -1, mjcVar.pts_count);
                    break;
                }
        }
    }
}
