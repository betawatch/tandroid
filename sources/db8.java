// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class db8 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb8 b;

    public /* synthetic */ db8(eb8 eb8Var, byte b) {
        this.a = b;
        this.b = eb8Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        int i;
        qb8 qb8Var;
        lb8 lb8Var;
        byte b = this.a;
        eb8 eb8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                lb8 lb8Var2 = eb8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) lb8Var2.N.get(num);
                lb8Var2.L = starGift;
                sb8 sb8Var = lb8Var2.q0;
                sk9 sk9Var = lb8Var2.K;
                if (starGift == null) {
                    if (sk9Var != null) {
                        sk9Var.i();
                        lb8Var2.K = null;
                    }
                } else if (sk9Var == null || !sk9Var.k(starGift.id)) {
                    i = ((e) sb8Var).currentAccount;
                    sk9 sk9Var2 = new sk9(i, lb8Var2.L.id, new db8(eb8Var, (byte) 2));
                    sk9Var2.w = true;
                    lb8Var2.K = sk9Var2;
                    sk9Var2.p(false);
                }
                lb8Var2.e();
                (sb8Var.J.getCurrentPosition() == 1 ? sb8Var.n : sb8Var.h).d();
                break;
            case 1:
                lb8 lb8Var3 = eb8Var.e;
                lb8Var3.h = ((Integer) obj).intValue();
                lb8Var3.r = null;
                lb8Var3.s = null;
                lb8Var3.J = null;
                lb8Var3.j(true);
                lb8Var3.i();
                lb8Var3.f(true);
                kb8 kb8Var = lb8Var3.E;
                if (kb8Var != null) {
                    kb8Var.invalidate();
                }
                sb8 sb8Var2 = lb8Var3.q0;
                lb8 lb8Var4 = sb8Var2.n;
                if (lb8Var4 != null && (qb8Var = lb8Var4.a) != null && (lb8Var = sb8Var2.h) != null) {
                    qb8Var.a(lb8Var.h);
                    break;
                }
                break;
            default:
                eb8Var.e.d();
                break;
        }
    }
}
