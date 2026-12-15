// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;

    public /* synthetic */ rb(fc fcVar, byte b) {
        this.a = b;
        this.b = fcVar;
    }

    @Override // qmc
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
