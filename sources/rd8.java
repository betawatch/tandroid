// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rd8 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef8 b;

    public /* synthetic */ rd8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                ef8Var.getClass();
                ef8Var.l3 = ((Long) obj).longValue();
                xd8 xd8Var = ef8Var.C1;
                if (xd8Var != null) {
                    xd8Var.Q(true);
                    ef8Var.C1.H2();
                }
                ef8Var.b0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    ef8Var.j3 = tL_premium_boostsStatus;
                    lj7.s1(ef8Var.d2).G0().b(ef8Var.c1, tL_premium_boostsStatus, new l85(ef8Var, tL_premium_boostsStatus, (byte) 21));
                    break;
                } else {
                    nmb nmbVar = ef8Var.k0;
                    if (nmbVar != null) {
                        nmbVar.k1 = false;
                        nmbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
