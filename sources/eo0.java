// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ qic c;

    public /* synthetic */ eo0(qic qicVar, qic qicVar2, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = qicVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ol.d3(new aw6(tL_error, this.b, this.c));
                break;
            default:
                ol.d3(new rd7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
