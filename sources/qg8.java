// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh8 b;

    public /* synthetic */ qg8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                wh8Var.getClass();
                cn.g3(new r98((Object) wh8Var, (Object) tL_error, (Object) tLObject, (byte) 2));
                break;
            case 1:
                wh8Var.getClass();
                cn.g3(new d28(wh8Var, tL_error, (byte) 25));
                break;
            case 2:
                wh8Var.getClass();
                cn.g3(new mg8(wh8Var, (byte) 5));
                break;
            default:
                cn.g3(new d28(wh8Var, tLObject, (byte) 24));
                break;
        }
    }
}
