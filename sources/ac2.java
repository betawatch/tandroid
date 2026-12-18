// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic2 b;

    public /* synthetic */ ac2(ic2 ic2Var, byte b) {
        this.a = b;
        this.b = ic2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ic2 ic2Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new hq1(ic2Var, tL_error, tLObject, (byte) 13));
                break;
            case 1:
                cm.f3(new cc2(ic2Var, (byte) 1));
                break;
            default:
                ic2Var.getClass();
                cm.f3(new cc2(ic2Var, (byte) 4));
                break;
        }
    }
}
