// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co6 b;

    public /* synthetic */ nn6(co6 co6Var, byte b) {
        this.a = b;
        this.b = co6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        co6 co6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new x96(co6Var, tL_error, (byte) 26));
                break;
            default:
                ol.d3(new mn6(co6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
