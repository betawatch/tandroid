// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg8 b;

    public /* synthetic */ qf8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                wg8Var.getClass();
                cn.g3(new m98((Object) wg8Var, (Object) tL_error, (Object) tLObject, (byte) 1));
                break;
            case 1:
                wg8Var.getClass();
                cn.g3(new t18(wg8Var, tL_error, (byte) 22));
                break;
            case 2:
                wg8Var.getClass();
                cn.g3(new mf8(wg8Var, (byte) 5));
                break;
            default:
                cn.g3(new t18(wg8Var, tLObject, (byte) 21));
                break;
        }
    }
}
