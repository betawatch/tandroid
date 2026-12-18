// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn4 b;

    public /* synthetic */ fm4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new hm4(bn4Var, tLObject, (byte) 1));
                break;
            default:
                bn4Var.getClass();
                cm.f3(new l43(bn4Var, tL_error, tLObject, (byte) 27));
                break;
        }
    }
}
