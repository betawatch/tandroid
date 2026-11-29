// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ug6(dh6 dh6Var, String str, byte b) {
        this.a = b;
        this.b = dh6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        dh6 dh6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new wg6(dh6Var, tL_error, str, tLObject));
                break;
            default:
                hm.c3(new wg6(dh6Var, tL_error, tLObject, str));
                break;
        }
    }
}
