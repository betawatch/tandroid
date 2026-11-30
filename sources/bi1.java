// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii1 b;

    public /* synthetic */ bi1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ii1 ii1Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new a31(ii1Var, tLObject, (byte) 26));
                break;
            case 1:
                hl.d3(new a31(ii1Var, tL_error, (byte) 25));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hl.d3(new zh1(ii1Var, (byte) 3));
                    break;
                }
                break;
            default:
                hl.d3(new tu0(ii1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}
