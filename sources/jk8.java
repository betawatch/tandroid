// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk8 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk8 b;

    public /* synthetic */ jk8(kk8 kk8Var, byte b) {
        this.a = b;
        this.b = kk8Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        int i;
        wk8 wk8Var;
        rk8 rk8Var;
        byte b = this.a;
        kk8 kk8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                rk8 rk8Var2 = kk8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) rk8Var2.Q.get(num);
                rk8Var2.O = starGift;
                yk8 yk8Var = rk8Var2.t0;
                ju9 ju9Var = rk8Var2.N;
                if (starGift == null) {
                    if (ju9Var != null) {
                        ju9Var.i();
                        rk8Var2.N = null;
                    }
                } else if (ju9Var == null || !ju9Var.k(starGift.id)) {
                    i = ((e) yk8Var).currentAccount;
                    ju9 ju9Var2 = new ju9(i, rk8Var2.O.id, new jk8(kk8Var, (byte) 2));
                    ju9Var2.x = true;
                    rk8Var2.N = ju9Var2;
                    ju9Var2.q(false);
                }
                rk8Var2.e();
                (yk8Var.M.getCurrentPosition() == 1 ? yk8Var.n : yk8Var.h).d();
                break;
            case 1:
                rk8 rk8Var3 = kk8Var.e;
                rk8Var3.h = ((Integer) obj).intValue();
                rk8Var3.r = null;
                rk8Var3.s = null;
                rk8Var3.M = null;
                rk8Var3.j(true);
                rk8Var3.i();
                rk8Var3.f(true);
                qk8 qk8Var = rk8Var3.H;
                if (qk8Var != null) {
                    qk8Var.invalidate();
                }
                yk8 yk8Var2 = rk8Var3.t0;
                rk8 rk8Var4 = yk8Var2.n;
                if (rk8Var4 != null && (wk8Var = rk8Var4.a) != null && (rk8Var = yk8Var2.h) != null) {
                    wk8Var.a(rk8Var.h);
                    break;
                }
                break;
            default:
                kk8Var.e.d();
                break;
        }
    }
}
