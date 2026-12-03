// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj1 b;

    public /* synthetic */ aj1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new x31(hj1Var, tLObject, (byte) 26));
                break;
            case 1:
                ol.d3(new x31(hj1Var, tL_error, (byte) 25));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ol.d3(new yi1(hj1Var, (byte) 3));
                    break;
                }
                break;
            default:
                ol.d3(new rv0(hj1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}
