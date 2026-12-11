// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec b;

    public /* synthetic */ qb(ec ecVar, byte b) {
        this.a = b;
        this.b = ecVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        ec ecVar = this.b;
        switch (b) {
            case 0:
                am.f3(new tg2(ecVar, (TLRPC.UserFull) obj, (byte) 22));
                break;
            case 1:
                ecVar.b0.commission_permille = ((Integer) obj).intValue();
                ecVar.M0();
                break;
            default:
                ecVar.b0.duration_months = ((Integer) ecVar.d0.get(((Integer) obj).intValue())).intValue();
                ecVar.M0();
                break;
        }
    }
}
