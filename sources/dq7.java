// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;

    public /* synthetic */ dq7(xq7 xq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new sp7(xq7Var, tLObject, (byte) 3));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    xq7Var.getClass();
                    break;
                } else {
                    xq7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
