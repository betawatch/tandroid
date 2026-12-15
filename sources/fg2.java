// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg2 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ fg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                vg2Var.T1 = true;
                vg2Var.P0(true);
                vg2Var.S1 = false;
                break;
            default:
                ii1 ii1Var = (ii1) obj;
                if (vg2Var.getContext() != null) {
                    gw1 gw1Var = vg2Var.q1;
                    eb6 eb6Var = new eb6(22, vg2Var.a, vg2Var.H0, vg2Var.getContext(), gw1Var);
                    eb6Var.m1(ii1Var);
                    eb6Var.l1(vg2Var.U1, true);
                    eb6Var.n1(vg2Var.q1.a());
                    eb6Var.H2 = new eg2(vg2Var, (byte) 2);
                    eb6Var.show();
                    break;
                }
                break;
        }
    }
}
