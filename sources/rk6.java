// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class rk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk6 b;

    public /* synthetic */ rk6(zk6 zk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    zk6Var.getMessagesController().d4((y1d) tLObject, false);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    zk6Var.getMessagesController().d4((y1d) tLObject, false);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof rcd)) {
                    zk6Var.getClass();
                    break;
                } else {
                    rcd rcdVar = (rcd) tLObject;
                    zk6Var.getMessagesController().b4(rcdVar.pts, -1, rcdVar.pts_count);
                    break;
                }
        }
    }
}
