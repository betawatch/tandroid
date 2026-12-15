// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;

    public /* synthetic */ rb(fc fcVar, byte b) {
        this.a = b;
        this.b = fcVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        fc fcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new ch2(fcVar, (TLRPC.UserFull) obj, (byte) 22));
                break;
            case 1:
                fcVar.b0.commission_permille = ((Integer) obj).intValue();
                fcVar.M0();
                break;
            default:
                fcVar.b0.duration_months = ((Integer) fcVar.d0.get(((Integer) obj).intValue())).intValue();
                fcVar.M0();
                break;
        }
    }
}
