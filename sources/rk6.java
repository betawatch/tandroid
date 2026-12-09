// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ rk6(al6 al6Var, String str, byte b) {
        this.a = b;
        this.b = al6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        al6 al6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new tk6(al6Var, tL_error, str, tLObject));
                break;
            default:
                bm.f3(new tk6(al6Var, tL_error, tLObject, str));
                break;
        }
    }
}
