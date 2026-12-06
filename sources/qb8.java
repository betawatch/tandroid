// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class qb8 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd8 b;

    public /* synthetic */ qb8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                dd8Var.getClass();
                dd8Var.k3 = ((Long) obj).longValue();
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null) {
                    wb8Var.Q(true);
                    dd8Var.B1.H2();
                }
                dd8Var.b0(true);
                break;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus != null) {
                    dd8Var.i3 = tL_premium_boostsStatus;
                    qh7.s1(dd8Var.c2).G0().b(dd8Var.b1, tL_premium_boostsStatus, new j75(dd8Var, tL_premium_boostsStatus, (byte) 19));
                    break;
                } else {
                    dkb dkbVar = dd8Var.j0;
                    if (dkbVar != null) {
                        dkbVar.k1 = false;
                        dkbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
