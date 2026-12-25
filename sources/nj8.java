// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj8 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj8 b;

    public /* synthetic */ nj8(oj8 oj8Var, byte b) {
        this.a = b;
        this.b = oj8Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        int i;
        ak8 ak8Var;
        vj8 vj8Var;
        byte b = this.a;
        oj8 oj8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                vj8 vj8Var2 = oj8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) vj8Var2.Q.get(num);
                vj8Var2.O = starGift;
                ck8 ck8Var = vj8Var2.t0;
                ot9 ot9Var = vj8Var2.N;
                if (starGift == null) {
                    if (ot9Var != null) {
                        ot9Var.i();
                        vj8Var2.N = null;
                    }
                } else if (ot9Var == null || !ot9Var.k(starGift.id)) {
                    i = ((e) ck8Var).currentAccount;
                    ot9 ot9Var2 = new ot9(i, vj8Var2.O.id, new nj8(oj8Var, (byte) 2));
                    ot9Var2.x = true;
                    vj8Var2.N = ot9Var2;
                    ot9Var2.q(false);
                }
                vj8Var2.e();
                (ck8Var.M.getCurrentPosition() == 1 ? ck8Var.n : ck8Var.h).d();
                break;
            case 1:
                vj8 vj8Var3 = oj8Var.e;
                vj8Var3.h = ((Integer) obj).intValue();
                vj8Var3.r = null;
                vj8Var3.s = null;
                vj8Var3.M = null;
                vj8Var3.j(true);
                vj8Var3.i();
                vj8Var3.f(true);
                uj8 uj8Var = vj8Var3.H;
                if (uj8Var != null) {
                    uj8Var.invalidate();
                }
                ck8 ck8Var2 = vj8Var3.t0;
                vj8 vj8Var4 = ck8Var2.n;
                if (vj8Var4 != null && (ak8Var = vj8Var4.a) != null && (vj8Var = ck8Var2.h) != null) {
                    ak8Var.a(vj8Var.h);
                    break;
                }
                break;
            default:
                oj8Var.e.d();
                break;
        }
    }
}
