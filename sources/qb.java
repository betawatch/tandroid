// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec b;

    public /* synthetic */ qb(ec ecVar, byte b) {
        this.a = b;
        this.b = ecVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        ec ecVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new qg2(ecVar, (TLRPC.UserFull) obj, (byte) 22));
                break;
            case 1:
                ecVar.b0.commission_permille = ((Integer) obj).intValue();
                ecVar.L0();
                break;
            default:
                ecVar.b0.duration_months = ((Integer) ecVar.d0.get(((Integer) obj).intValue())).intValue();
                ecVar.L0();
                break;
        }
    }
}
