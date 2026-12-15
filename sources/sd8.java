// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sd8 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff8 b;

    public /* synthetic */ sd8(ff8 ff8Var, byte b) {
        this.a = b;
        this.b = ff8Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                ff8Var.getClass();
                ff8Var.l3 = ((Long) obj).longValue();
                yd8 yd8Var = ff8Var.C1;
                if (yd8Var != null) {
                    yd8Var.Q(true);
                    ff8Var.C1.H2();
                }
                ff8Var.b0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    ff8Var.j3 = tL_premium_boostsStatus;
                    mj7.s1(ff8Var.d2).G0().b(ff8Var.c1, tL_premium_boostsStatus, new m85(ff8Var, tL_premium_boostsStatus, (byte) 21));
                    break;
                } else {
                    qmb qmbVar = ff8Var.k0;
                    if (qmbVar != null) {
                        qmbVar.k1 = false;
                        qmbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
