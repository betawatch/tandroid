// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn4 b;

    public /* synthetic */ bn4(yn4 yn4Var, byte b) {
        this.a = b;
        this.b = yn4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        yn4 yn4Var = this.b;
        switch (b) {
            case 0:
                an.h3(new dn4(yn4Var, tLObject, (byte) 2));
                break;
            default:
                yn4Var.getClass();
                an.h3(new o33(yn4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
