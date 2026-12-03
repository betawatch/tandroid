// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px0 b;

    public /* synthetic */ ox0(px0 px0Var, byte b) {
        this.a = b;
        this.b = px0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        px0 px0Var = this.b;
        switch (b) {
            case 0:
                ux0 ux0Var = px0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    zg7.s1(ux0Var.I).X3((TLRPC.TL_updates) tLObject, false);
                }
                ol.d3(new tw0(ux0Var, (byte) 16));
                break;
            default:
                ol.d3(new rv0(px0Var, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
