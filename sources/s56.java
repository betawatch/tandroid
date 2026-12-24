// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s56 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u56 b;

    public /* synthetic */ s56(u56 u56Var, byte b) {
        this.a = b;
        this.b = u56Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        u56 u56Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new k56(u56Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                cn.g3(new ef5(u56Var, tL_error, (byte) 24));
                break;
        }
    }
}
