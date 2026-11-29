// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja2 b;

    public /* synthetic */ ca2(ja2 ja2Var, byte b) {
        this.a = b;
        this.b = ja2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ja2 ja2Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new oo1(ja2Var, tL_error, tLObject));
                break;
            case 1:
                hm.c3(new ea2(ja2Var, (byte) 1));
                break;
            default:
                ja2Var.getClass();
                hm.c3(new ea2(ja2Var, (byte) 4));
                break;
        }
    }
}
