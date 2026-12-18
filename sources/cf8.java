// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg8 b;

    public /* synthetic */ cf8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                lg8Var.getClass();
                cm.f3(new ln7((Object) lg8Var, (Object) tL_error, (Object) tLObject, (byte) 28));
                break;
            case 1:
                lg8Var.getClass();
                cm.f3(new j18(lg8Var, tL_error, (byte) 22));
                break;
            case 2:
                lg8Var.getClass();
                cm.f3(new ye8(lg8Var, (byte) 5));
                break;
            default:
                cm.f3(new j18(lg8Var, tLObject, (byte) 21));
                break;
        }
    }
}
