// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc b;

    public /* synthetic */ ob(cc ccVar, byte b) {
        this.a = b;
        this.b = ccVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        cc ccVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new ff2(ccVar, (TLRPC.UserFull) obj, (byte) 22));
                break;
            case 1:
                ccVar.b0.commission_permille = ((Integer) obj).intValue();
                ccVar.K0();
                break;
            default:
                ccVar.b0.duration_months = ((Integer) ccVar.d0.get(((Integer) obj).intValue())).intValue();
                ccVar.K0();
                break;
        }
    }
}
