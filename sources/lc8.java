// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc8 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc8 b;

    public /* synthetic */ lc8(mc8 mc8Var, byte b) {
        this.a = b;
        this.b = mc8Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        int i;
        yc8 yc8Var;
        tc8 tc8Var;
        byte b = this.a;
        mc8 mc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                tc8 tc8Var2 = mc8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) tc8Var2.N.get(num);
                tc8Var2.L = starGift;
                ad8 ad8Var = tc8Var2.q0;
                am9 am9Var = tc8Var2.K;
                if (starGift == null) {
                    if (am9Var != null) {
                        am9Var.i();
                        tc8Var2.K = null;
                    }
                } else if (am9Var == null || !am9Var.k(starGift.id)) {
                    i = ((e) ad8Var).currentAccount;
                    am9 am9Var2 = new am9(i, tc8Var2.L.id, new lc8(mc8Var, (byte) 2));
                    am9Var2.w = true;
                    tc8Var2.K = am9Var2;
                    am9Var2.q(false);
                }
                tc8Var2.e();
                (ad8Var.J.getCurrentPosition() == 1 ? ad8Var.n : ad8Var.h).d();
                break;
            case 1:
                tc8 tc8Var3 = mc8Var.e;
                tc8Var3.h = ((Integer) obj).intValue();
                tc8Var3.r = null;
                tc8Var3.s = null;
                tc8Var3.J = null;
                tc8Var3.j(true);
                tc8Var3.i();
                tc8Var3.f(true);
                sc8 sc8Var = tc8Var3.E;
                if (sc8Var != null) {
                    sc8Var.invalidate();
                }
                ad8 ad8Var2 = tc8Var3.q0;
                tc8 tc8Var4 = ad8Var2.n;
                if (tc8Var4 != null && (yc8Var = tc8Var4.a) != null && (tc8Var = ad8Var2.h) != null) {
                    yc8Var.a(tc8Var.h);
                    break;
                }
                break;
            default:
                mc8Var.e.d();
                break;
        }
    }
}
