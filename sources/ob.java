// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc b;

    public /* synthetic */ ob(cc ccVar, byte b) {
        this.a = b;
        this.b = ccVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        cc ccVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new lg2(ccVar, (TLRPC.UserFull) obj, (byte) 22));
                break;
            case 1:
                ccVar.b0.commission_permille = ((Integer) obj).intValue();
                ccVar.L0();
                break;
            default:
                ccVar.b0.duration_months = ((Integer) ccVar.d0.get(((Integer) obj).intValue())).intValue();
                ccVar.L0();
                break;
        }
    }
}
