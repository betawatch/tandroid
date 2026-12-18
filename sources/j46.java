// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j46 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l46 b;

    public /* synthetic */ j46(l46 l46Var, byte b) {
        this.a = b;
        this.b = l46Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        l46 l46Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new dn4(l46Var, tL_error, tLObject, (byte) 29));
                break;
            default:
                cm.f3(new dg5(l46Var, tL_error, (byte) 22));
                break;
        }
    }
}
