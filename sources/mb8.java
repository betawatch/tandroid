// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mb8 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb8 b;

    public /* synthetic */ mb8(nb8 nb8Var, byte b) {
        this.a = b;
        this.b = nb8Var;
    }

    @Override // glc
    public final void a(Object obj) {
        int i;
        zb8 zb8Var;
        ub8 ub8Var;
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                ub8 ub8Var2 = nb8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) ub8Var2.N.get(num);
                ub8Var2.L = starGift;
                bc8 bc8Var = ub8Var2.q0;
                al9 al9Var = ub8Var2.K;
                if (starGift == null) {
                    if (al9Var != null) {
                        al9Var.i();
                        ub8Var2.K = null;
                    }
                } else if (al9Var == null || !al9Var.k(starGift.id)) {
                    i = ((e) bc8Var).currentAccount;
                    al9 al9Var2 = new al9(i, ub8Var2.L.id, new mb8(nb8Var, (byte) 2));
                    al9Var2.x = true;
                    ub8Var2.K = al9Var2;
                    al9Var2.r(false);
                }
                ub8Var2.e();
                (bc8Var.J.getCurrentPosition() == 1 ? bc8Var.n : bc8Var.h).d();
                break;
            case 1:
                ub8 ub8Var3 = nb8Var.e;
                ub8Var3.h = ((Integer) obj).intValue();
                ub8Var3.r = null;
                ub8Var3.s = null;
                ub8Var3.J = null;
                ub8Var3.j(true);
                ub8Var3.i();
                ub8Var3.f(true);
                tb8 tb8Var = ub8Var3.E;
                if (tb8Var != null) {
                    tb8Var.invalidate();
                }
                bc8 bc8Var2 = ub8Var3.q0;
                ub8 ub8Var4 = bc8Var2.n;
                if (ub8Var4 != null && (zb8Var = ub8Var4.a) != null && (ub8Var = bc8Var2.h) != null) {
                    zb8Var.a(ub8Var.h);
                    break;
                }
                break;
            default:
                nb8Var.e.d();
                break;
        }
    }
}
