// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;

    public /* synthetic */ lo7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new co7(ep7Var, tLObject, (byte) 3));
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ep7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
