// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf2 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf2 b;

    public /* synthetic */ bf2(rf2 rf2Var, byte b) {
        this.a = b;
        this.b = rf2Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        rf2 rf2Var = this.b;
        switch (b) {
            case 0:
                rf2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                rf2Var.T1 = true;
                rf2Var.P0(true);
                rf2Var.S1 = false;
                break;
            default:
                kh1 kh1Var = (kh1) obj;
                if (rf2Var.getContext() != null) {
                    ov1 ov1Var = rf2Var.q1;
                    o76 o76Var = new o76(22, rf2Var.a, rf2Var.H0, rf2Var.getContext(), ov1Var);
                    o76Var.m1(kh1Var);
                    o76Var.l1(rf2Var.U1, true);
                    o76Var.n1(rf2Var.q1.a());
                    o76Var.H2 = new af2(rf2Var, (byte) 2);
                    o76Var.show();
                    break;
                }
                break;
        }
    }
}
