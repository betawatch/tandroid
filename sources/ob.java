// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc b;

    public /* synthetic */ ob(cc ccVar, byte b) {
        this.a = b;
        this.b = ccVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        cc ccVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new lg2(ccVar, (TLRPC.UserFull) obj, (byte) 22));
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
