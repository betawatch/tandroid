// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g88 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t98 b;

    public /* synthetic */ g88(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                t98Var.getClass();
                t98Var.A3 = ((Long) obj).longValue();
                m88 m88Var = t98Var.R1;
                if (m88Var != null) {
                    m88Var.P(true);
                    t98Var.R1.K2();
                }
                t98Var.h0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    t98Var.y3 = tL_premium_boostsStatus;
                    ef7.s1(t98Var.s2).G0().b(t98Var.r1, tL_premium_boostsStatus, new c55(t98Var, tL_premium_boostsStatus, (byte) 19));
                    break;
                } else {
                    jgb jgbVar = t98Var.z0;
                    if (jgbVar != null) {
                        jgbVar.k1 = false;
                        jgbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
