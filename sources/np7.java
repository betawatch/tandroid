// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;

    public /* synthetic */ np7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new cp7(hq7Var, tLObject, (byte) 3));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    hq7Var.getClass();
                    break;
                } else {
                    hq7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
