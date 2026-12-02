// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aa8 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob8 b;

    public /* synthetic */ aa8(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                ob8Var.getClass();
                ob8Var.E3 = ((Long) obj).longValue();
                ga8 ga8Var = ob8Var.V1;
                if (ga8Var != null) {
                    ga8Var.Q(true);
                    ob8Var.V1.J2();
                }
                ob8Var.j0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    ob8Var.C3 = tL_premium_boostsStatus;
                    zg7.s1(ob8Var.w2).G0().b(ob8Var.v1, tL_premium_boostsStatus, new u65(ob8Var, tL_premium_boostsStatus, (byte) 19));
                    break;
                } else {
                    hib hibVar = ob8Var.D0;
                    if (hibVar != null) {
                        hibVar.k1 = false;
                        hibVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
