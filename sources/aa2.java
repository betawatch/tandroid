// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha2 b;

    public /* synthetic */ aa2(ha2 ha2Var, byte b) {
        this.a = b;
        this.b = ha2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new co1(ha2Var, tL_error, tLObject));
                break;
            case 1:
                gl.d3(new ca2(ha2Var, (byte) 1));
                break;
            default:
                ha2Var.getClass();
                gl.d3(new ca2(ha2Var, (byte) 4));
                break;
        }
    }
}
