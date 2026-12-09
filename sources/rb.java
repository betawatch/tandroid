// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;

    public /* synthetic */ rb(fc fcVar, byte b) {
        this.a = b;
        this.b = fcVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        fc fcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new ug2(fcVar, (TLRPC.UserFull) obj, (byte) 22));
                break;
            case 1:
                fcVar.b0.commission_permille = ((Integer) obj).intValue();
                fcVar.L0();
                break;
            default:
                fcVar.b0.duration_months = ((Integer) fcVar.d0.get(((Integer) obj).intValue())).intValue();
                fcVar.L0();
                break;
        }
    }
}
