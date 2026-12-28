// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec8 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc8 b;

    public /* synthetic */ ec8(fc8 fc8Var, byte b) {
        this.a = b;
        this.b = fc8Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        int i;
        rc8 rc8Var;
        mc8 mc8Var;
        byte b = this.a;
        fc8 fc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                mc8 mc8Var2 = fc8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) mc8Var2.Q.get(num);
                mc8Var2.O = starGift;
                uc8 uc8Var = mc8Var2.t0;
                dl9 dl9Var = mc8Var2.N;
                if (starGift == null) {
                    if (dl9Var != null) {
                        dl9Var.i();
                        mc8Var2.N = null;
                    }
                } else if (dl9Var == null || !dl9Var.k(starGift.id)) {
                    i = ((e) uc8Var).currentAccount;
                    dl9 dl9Var2 = new dl9(i, mc8Var2.O.id, new ec8(fc8Var, (byte) 2));
                    dl9Var2.x = true;
                    mc8Var2.N = dl9Var2;
                    dl9Var2.q(false);
                }
                mc8Var2.e();
                (uc8Var.M.getCurrentPosition() == 1 ? uc8Var.n : uc8Var.h).d();
                break;
            case 1:
                mc8 mc8Var3 = fc8Var.e;
                mc8Var3.h = ((Integer) obj).intValue();
                mc8Var3.r = null;
                mc8Var3.s = null;
                mc8Var3.M = null;
                mc8Var3.j(true);
                mc8Var3.i();
                mc8Var3.f(true);
                lc8 lc8Var = mc8Var3.H;
                if (lc8Var != null) {
                    lc8Var.invalidate();
                }
                uc8 uc8Var2 = mc8Var3.t0;
                mc8 mc8Var4 = uc8Var2.n;
                if (mc8Var4 != null && (rc8Var = mc8Var4.a) != null && (mc8Var = uc8Var2.h) != null) {
                    rc8Var.a(mc8Var.h);
                    break;
                }
                break;
            default:
                fc8Var.e.d();
                break;
        }
    }
}
