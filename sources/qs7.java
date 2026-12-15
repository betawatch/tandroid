// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt7 b;

    public /* synthetic */ qs7(mt7 mt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new fl7(mt7Var, tLObject, (byte) 10));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    mt7Var.getClass();
                    break;
                } else {
                    mt7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
