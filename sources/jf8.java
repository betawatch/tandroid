// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jf8 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg8 b;

    public /* synthetic */ jf8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                vg8Var.getClass();
                vg8Var.l3 = ((Long) obj).longValue();
                pf8 pf8Var = vg8Var.C1;
                if (pf8Var != null) {
                    pf8Var.Q(true);
                    vg8Var.C1.I2();
                }
                vg8Var.b0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    vg8Var.j3 = tL_premium_boostsStatus;
                    pk7.u1(vg8Var.d2).G0().b(vg8Var.c1, tL_premium_boostsStatus, new w85(vg8Var, tL_premium_boostsStatus, (byte) 23));
                    break;
                } else {
                    qob qobVar = vg8Var.k0;
                    if (qobVar != null) {
                        qobVar.k1 = false;
                        qobVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
