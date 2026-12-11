// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qr7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms7 b;

    public /* synthetic */ qr7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                am.f3(new fk7(ms7Var, tLObject, (byte) 10));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    ms7Var.getClass();
                    break;
                } else {
                    ms7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
