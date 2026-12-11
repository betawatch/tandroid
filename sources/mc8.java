// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class mc8 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd8 b;

    public /* synthetic */ mc8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                zd8Var.getClass();
                zd8Var.k3 = ((Long) obj).longValue();
                sc8 sc8Var = zd8Var.B1;
                if (sc8Var != null) {
                    sc8Var.Q(true);
                    zd8Var.B1.I2();
                }
                zd8Var.b0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    zd8Var.i3 = tL_premium_boostsStatus;
                    li7.s1(zd8Var.c2).G0().b(zd8Var.b1, tL_premium_boostsStatus, new t75(zd8Var, tL_premium_boostsStatus, (byte) 21));
                    break;
                } else {
                    ukb ukbVar = zd8Var.j0;
                    if (ukbVar != null) {
                        ukbVar.k1 = false;
                        ukbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
