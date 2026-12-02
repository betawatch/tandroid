// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui1 b;

    public /* synthetic */ ni1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new l31(ui1Var, tLObject, (byte) 26));
                break;
            case 1:
                gl.d3(new l31(ui1Var, tL_error, (byte) 25));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(new li1(ui1Var, (byte) 3));
                    break;
                }
                break;
            default:
                gl.d3(new fv0(ui1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}
