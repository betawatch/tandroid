// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go4 b;

    public /* synthetic */ jn4(go4 go4Var, byte b) {
        this.a = b;
        this.b = go4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        go4 go4Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ln4(go4Var, tLObject, (byte) 2));
                break;
            default:
                go4Var.getClass();
                cn.g3(new x33(go4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
