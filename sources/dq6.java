// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class dq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq6 b;

    public /* synthetic */ dq6(lq6 lq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    lq6Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    lq6Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof ukc)) {
                    lq6Var.getClass();
                    break;
                } else {
                    ukc ukcVar = (ukc) tLObject;
                    lq6Var.getMessagesController().d4(ukcVar.pts, -1, ukcVar.pts_count);
                    break;
                }
        }
    }
}
