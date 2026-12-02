// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi4 b;

    public /* synthetic */ jh4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new c24(hi4Var, tLObject, (byte) 27));
                break;
            default:
                hi4Var.getClass();
                ol.d3(new dx2(hi4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
