// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd2 b;

    public /* synthetic */ sc2(bd2 bd2Var, byte b) {
        this.a = b;
        this.b = bd2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bd2 bd2Var = this.b;
        switch (b) {
            case 0:
                an.h3(new cr1(bd2Var, tL_error, tLObject, (byte) 14));
                break;
            case 1:
                an.h3(new uc2(bd2Var, (byte) 2));
                break;
            default:
                bd2Var.getClass();
                an.h3(new uc2(bd2Var, (byte) 3));
                break;
        }
    }
}
