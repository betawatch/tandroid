// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;

    public /* synthetic */ rb(fc fcVar, byte b) {
        this.a = b;
        this.b = fcVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        fc fcVar = this.b;
        switch (b) {
            case 0:
                an.h3(new zi2(fcVar, (TLRPC.UserFull) obj, (byte) 22));
                break;
            case 1:
                fcVar.e0.commission_permille = ((Integer) obj).intValue();
                fcVar.T0();
                break;
            default:
                fcVar.e0.duration_months = ((Integer) fcVar.g0.get(((Integer) obj).intValue())).intValue();
                fcVar.T0();
                break;
        }
    }
}
