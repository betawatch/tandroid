// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc8 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc8 b;

    public /* synthetic */ fc8(gc8 gc8Var, byte b) {
        this.a = b;
        this.b = gc8Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        int i;
        sc8 sc8Var;
        nc8 nc8Var;
        byte b = this.a;
        gc8 gc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                nc8 nc8Var2 = gc8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) nc8Var2.N.get(num);
                nc8Var2.L = starGift;
                uc8 uc8Var = nc8Var2.q0;
                ul9 ul9Var = nc8Var2.K;
                if (starGift == null) {
                    if (ul9Var != null) {
                        ul9Var.i();
                        nc8Var2.K = null;
                    }
                } else if (ul9Var == null || !ul9Var.k(starGift.id)) {
                    i = ((e) uc8Var).currentAccount;
                    ul9 ul9Var2 = new ul9(i, nc8Var2.L.id, new fc8(gc8Var, (byte) 2));
                    ul9Var2.w = true;
                    nc8Var2.K = ul9Var2;
                    ul9Var2.q(false);
                }
                nc8Var2.e();
                (uc8Var.J.getCurrentPosition() == 1 ? uc8Var.n : uc8Var.h).d();
                break;
            case 1:
                nc8 nc8Var3 = gc8Var.e;
                nc8Var3.h = ((Integer) obj).intValue();
                nc8Var3.r = null;
                nc8Var3.s = null;
                nc8Var3.J = null;
                nc8Var3.j(true);
                nc8Var3.i();
                nc8Var3.f(true);
                mc8 mc8Var = nc8Var3.E;
                if (mc8Var != null) {
                    mc8Var.invalidate();
                }
                uc8 uc8Var2 = nc8Var3.q0;
                nc8 nc8Var4 = uc8Var2.n;
                if (nc8Var4 != null && (sc8Var = nc8Var4.a) != null && (nc8Var = uc8Var2.h) != null) {
                    sc8Var.a(nc8Var.h);
                    break;
                }
                break;
            default:
                gc8Var.e.d();
                break;
        }
    }
}
