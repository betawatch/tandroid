// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv5 b;

    public /* synthetic */ tv5(wv5 wv5Var, byte b) {
        this.a = b;
        this.b = wv5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wv5 wv5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new uv5(wv5Var, tL_error, tLObject, (byte) 0));
                break;
            default:
                gl.d3(new tj5(wv5Var, tL_error, (byte) 11));
                break;
        }
    }
}
