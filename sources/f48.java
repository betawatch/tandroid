// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f48 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l58 b;

    public /* synthetic */ f48(l58 l58Var, byte b) {
        this.a = b;
        this.b = l58Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        l58 l58Var = this.b;
        switch (b) {
            case 0:
                l58Var.getClass();
                gl.d3(new ah7(l58Var, tL_error, tLObject, (byte) 22));
                break;
            case 1:
                l58Var.getClass();
                gl.d3(new cp7(l58Var, tL_error, (byte) 27));
                break;
            case 2:
                l58Var.getClass();
                gl.d3(new b48(l58Var, (byte) 5));
                break;
            default:
                gl.d3(new cp7(l58Var, tLObject, (byte) 26));
                break;
        }
    }
}
