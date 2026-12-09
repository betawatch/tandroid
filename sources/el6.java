// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class el6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ el6(fl6 fl6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = fl6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new bl6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                bm.f3(new bl6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
