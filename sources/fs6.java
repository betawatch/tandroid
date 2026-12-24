// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fs6(ps6 ps6Var, String str, byte b) {
        this.a = b;
        this.b = ps6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        ps6 ps6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new hs6(ps6Var, tL_error, str, tLObject));
                break;
            default:
                cn.g3(new hs6(ps6Var, tL_error, tLObject, str));
                break;
        }
    }
}
