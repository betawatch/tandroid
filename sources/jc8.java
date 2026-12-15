// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc8 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc8 b;

    public /* synthetic */ jc8(kc8 kc8Var, byte b) {
        this.a = b;
        this.b = kc8Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        int i;
        wc8 wc8Var;
        rc8 rc8Var;
        byte b = this.a;
        kc8 kc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rc8 rc8Var2 = kc8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) rc8Var2.N.get(num);
                rc8Var2.L = starGift;
                yc8 yc8Var = rc8Var2.q0;
                yl9 yl9Var = rc8Var2.K;
                if (starGift == null) {
                    if (yl9Var != null) {
                        yl9Var.i();
                        rc8Var2.K = null;
                    }
                } else if (yl9Var == null || !yl9Var.k(starGift.id)) {
                    i = ((e) yc8Var).currentAccount;
                    yl9 yl9Var2 = new yl9(i, rc8Var2.L.id, new jc8(kc8Var, (byte) 2));
                    yl9Var2.w = true;
                    rc8Var2.K = yl9Var2;
                    yl9Var2.q(false);
                }
                rc8Var2.e();
                (yc8Var.J.getCurrentPosition() == 1 ? yc8Var.n : yc8Var.h).d();
                break;
            case 1:
                rc8 rc8Var3 = kc8Var.e;
                rc8Var3.h = ((Integer) obj).intValue();
                rc8Var3.r = null;
                rc8Var3.s = null;
                rc8Var3.J = null;
                rc8Var3.j(true);
                rc8Var3.i();
                rc8Var3.f(true);
                qc8 qc8Var = rc8Var3.E;
                if (qc8Var != null) {
                    qc8Var.invalidate();
                }
                yc8 yc8Var2 = rc8Var3.q0;
                rc8 rc8Var4 = yc8Var2.n;
                if (rc8Var4 != null && (wc8Var = rc8Var4.a) != null && (rc8Var = yc8Var2.h) != null) {
                    wc8Var.a(rc8Var.h);
                    break;
                }
                break;
            default:
                kc8Var.e.d();
                break;
        }
    }
}
