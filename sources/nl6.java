// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm6 b;

    public /* synthetic */ nl6(cm6 cm6Var, byte b) {
        this.a = b;
        this.b = cm6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cm6 cm6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new x56(cm6Var, tL_error, (byte) 27));
                break;
            default:
                hm.c3(new ml6(cm6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
