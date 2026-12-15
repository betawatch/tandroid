// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;

    public /* synthetic */ rs7(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new gl7(nt7Var, tLObject, (byte) 10));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    nt7Var.getClass();
                    break;
                } else {
                    nt7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
