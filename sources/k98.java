// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k98 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya8 b;

    public /* synthetic */ k98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                ya8Var.getClass();
                ya8Var.A3 = ((Long) obj).longValue();
                q98 q98Var = ya8Var.R1;
                if (q98Var != null) {
                    q98Var.Q(true);
                    ya8Var.R1.K2();
                }
                ya8Var.h0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    ya8Var.y3 = tL_premium_boostsStatus;
                    fg7.s1(ya8Var.s2).G0().b(ya8Var.r1, tL_premium_boostsStatus, new z55(ya8Var, tL_premium_boostsStatus, (byte) 19));
                    break;
                } else {
                    ohb ohbVar = ya8Var.z0;
                    if (ohbVar != null) {
                        ohbVar.k1 = false;
                        ohbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
