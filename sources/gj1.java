// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj1 b;

    public /* synthetic */ gj1(nj1 nj1Var, byte b) {
        this.a = b;
        this.b = nj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nj1 nj1Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new d41(nj1Var, tLObject, (byte) 26));
                break;
            case 1:
                ul.e3(new d41(nj1Var, tL_error, (byte) 25));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ul.e3(new ej1(nj1Var, (byte) 3));
                    break;
                }
                break;
            default:
                ul.e3(new xv0(nj1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}
