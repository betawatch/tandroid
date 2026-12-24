// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc b;

    public /* synthetic */ rb(fc fcVar, byte b) {
        this.a = b;
        this.b = fcVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        fc fcVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new jj2(fcVar, (TLRPC.UserFull) obj, (byte) 22));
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
