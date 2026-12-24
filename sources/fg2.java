// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg2 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ fg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.U1 = (TL_stories.TL_premium_boostsStatus) obj;
                vg2Var.T1 = true;
                vg2Var.Q0(true);
                vg2Var.S1 = false;
                break;
            default:
                fi1 fi1Var = (fi1) obj;
                if (vg2Var.getContext() != null) {
                    zv1 zv1Var = vg2Var.q1;
                    qb6 qb6Var = new qb6(22, vg2Var.a, vg2Var.H0, vg2Var.getContext(), zv1Var);
                    qb6Var.n1(fi1Var);
                    qb6Var.m1(vg2Var.U1, true);
                    qb6Var.o1(vg2Var.q1.a());
                    qb6Var.H2 = new eg2(vg2Var, (byte) 2);
                    qb6Var.show();
                    break;
                }
                break;
        }
    }
}
