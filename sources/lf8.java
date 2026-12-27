// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg8 b;

    public /* synthetic */ lf8(rg8 rg8Var, byte b) {
        this.a = b;
        this.b = rg8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rg8 rg8Var = this.b;
        switch (b) {
            case 0:
                rg8Var.getClass();
                an.h3(new h98((Object) rg8Var, (Object) tL_error, (Object) tLObject, (byte) 1));
                break;
            case 1:
                rg8Var.getClass();
                an.h3(new n18(rg8Var, tL_error, (byte) 22));
                break;
            case 2:
                rg8Var.getClass();
                an.h3(new hf8(rg8Var, (byte) 4));
                break;
            default:
                an.h3(new n18(rg8Var, tLObject, (byte) 21));
                break;
        }
    }
}
