// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh4 b;

    public /* synthetic */ ng4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new h14(lh4Var, tLObject, (byte) 27));
                break;
            default:
                lh4Var.getClass();
                gl.d3(new kw2(lh4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
