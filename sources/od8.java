// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class od8 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    public /* synthetic */ od8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                bf8Var.getClass();
                bf8Var.l3 = ((Long) obj).longValue();
                ud8 ud8Var = bf8Var.C1;
                if (ud8Var != null) {
                    ud8Var.Q(true);
                    bf8Var.C1.H2();
                }
                bf8Var.b0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    bf8Var.j3 = tL_premium_boostsStatus;
                    ij7.s1(bf8Var.d2).G0().b(bf8Var.c1, tL_premium_boostsStatus, new j85(bf8Var, tL_premium_boostsStatus, (byte) 21));
                    break;
                } else {
                    gmb gmbVar = bf8Var.k0;
                    if (gmbVar != null) {
                        gmbVar.k1 = false;
                        gmbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
