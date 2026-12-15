// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt7 b;

    public /* synthetic */ ns7(jt7 jt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new cl7(jt7Var, tLObject, (byte) 9));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    jt7Var.getClass();
                    break;
                } else {
                    jt7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
