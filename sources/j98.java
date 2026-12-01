// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j98 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa8 b;

    public /* synthetic */ j98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                xa8Var.getClass();
                xa8Var.A3 = ((Long) obj).longValue();
                p98 p98Var = xa8Var.R1;
                if (p98Var != null) {
                    p98Var.Q(true);
                    xa8Var.R1.J2();
                }
                xa8Var.h0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    xa8Var.y3 = tL_premium_boostsStatus;
                    fg7.s1(xa8Var.s2).G0().b(xa8Var.r1, tL_premium_boostsStatus, new a65(xa8Var, tL_premium_boostsStatus, (byte) 19));
                    break;
                } else {
                    nhb nhbVar = xa8Var.z0;
                    if (nhbVar != null) {
                        nhbVar.k1 = false;
                        nhbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
