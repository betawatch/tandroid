// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk1 b;

    public /* synthetic */ ek1(mk1 mk1Var, byte b) {
        this.a = b;
        this.b = mk1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mk1 mk1Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new m21(mk1Var, tLObject, (byte) 28));
                break;
            case 1:
                cm.f3(new m21(mk1Var, tL_error, (byte) 27));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cm.f3(new dk1(mk1Var, (byte) 5));
                    break;
                }
                break;
            default:
                cm.f3(new lx0(mk1Var, tL_error, tLObject, (byte) 19));
                break;
        }
    }
}
