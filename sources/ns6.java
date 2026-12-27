// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ ns6(os6 os6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = os6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                an.h3(new ks6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                an.h3(new ks6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
