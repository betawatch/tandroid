// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw6 b;

    public /* synthetic */ qv6(fw6 fw6Var, byte b) {
        this.a = b;
        this.b = fw6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fw6 fw6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new ps6((Object) fw6Var, (Object) tL_error, (byte) 8));
                break;
            default:
                cm.f3(new pv6(fw6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
