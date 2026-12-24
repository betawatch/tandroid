// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll1 b;

    public /* synthetic */ cl1(ll1 ll1Var, byte b) {
        this.a = b;
        this.b = ll1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ll1 ll1Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new h31(ll1Var, tLObject, (byte) 29));
                break;
            case 1:
                cn.g3(new h31(ll1Var, tL_error, (byte) 28));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cn.g3(new bl1(ll1Var, (byte) 5));
                    break;
                }
                break;
            default:
                cn.g3(new ky0(ll1Var, tL_error, tLObject, (byte) 19));
                break;
        }
    }
}
