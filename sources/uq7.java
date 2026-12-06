// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr7 b;

    public /* synthetic */ uq7(rr7 rr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new sj7(rr7Var, tLObject, (byte) 7));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    rr7Var.getClass();
                    break;
                } else {
                    rr7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
