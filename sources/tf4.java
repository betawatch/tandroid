// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg4 b;

    public /* synthetic */ tf4(rg4 rg4Var, byte b) {
        this.a = b;
        this.b = rg4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rg4 rg4Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new lx3(rg4Var, tLObject, (byte) 29));
                break;
            default:
                rg4Var.getClass();
                hm.c3(new wf4((Object) rg4Var, (Object) tL_error, (Object) tLObject, (byte) 0));
                break;
        }
    }
}
