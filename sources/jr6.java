// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ jr6(kr6 kr6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = kr6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cm.f3(new gr6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                cm.f3(new gr6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
