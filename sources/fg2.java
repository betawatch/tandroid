// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg2 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ fg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // zmc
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
                    cb6 cb6Var = new cb6(22, vg2Var.a, vg2Var.H0, vg2Var.getContext(), gw1Var);
                    cb6Var.m1(ii1Var);
                    cb6Var.l1(vg2Var.U1, true);
                    cb6Var.n1(vg2Var.q1.a());
                    cb6Var.H2 = new eg2(vg2Var, (byte) 2);
                    cb6Var.show();
                    break;
                }
                break;
        }
    }
}
