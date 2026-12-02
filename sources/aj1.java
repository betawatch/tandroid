// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
