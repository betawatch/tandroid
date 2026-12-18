// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy0 b;

    public /* synthetic */ ny0(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                ty0 ty0Var = oy0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ep7.s1(ty0Var.L).Z3((TLRPC.TL_updates) tLObject, false);
                }
                cm.f3(new sx0(ty0Var, (byte) 16));
                break;
            default:
                cm.f3(new lx0(oy0Var, tLObject, tL_error, (byte) 1));
                break;
        }
    }
}
