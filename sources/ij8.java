// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij8 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj8 b;

    public /* synthetic */ ij8(jj8 jj8Var, byte b) {
        this.a = b;
        this.b = jj8Var;
    }

    @Override // ege
    public final void a(Object obj) {
        int i;
        vj8 vj8Var;
        qj8 qj8Var;
        byte b = this.a;
        jj8 jj8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                qj8 qj8Var2 = jj8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) qj8Var2.Q.get(num);
                qj8Var2.O = starGift;
                xj8 xj8Var = qj8Var2.t0;
                kt9 kt9Var = qj8Var2.N;
                if (starGift == null) {
                    if (kt9Var != null) {
                        kt9Var.i();
                        qj8Var2.N = null;
                    }
                } else if (kt9Var == null || !kt9Var.k(starGift.id)) {
                    i = ((e) xj8Var).currentAccount;
                    kt9 kt9Var2 = new kt9(i, qj8Var2.O.id, new ij8(jj8Var, (byte) 2));
                    kt9Var2.x = true;
                    qj8Var2.N = kt9Var2;
                    kt9Var2.q(false);
                }
                qj8Var2.e();
                (xj8Var.M.getCurrentPosition() == 1 ? xj8Var.n : xj8Var.h).d();
                break;
            case 1:
                qj8 qj8Var3 = jj8Var.e;
                qj8Var3.h = ((Integer) obj).intValue();
                qj8Var3.r = null;
                qj8Var3.s = null;
                qj8Var3.M = null;
                qj8Var3.j(true);
                qj8Var3.i();
                qj8Var3.f(true);
                pj8 pj8Var = qj8Var3.H;
                if (pj8Var != null) {
                    pj8Var.invalidate();
                }
                xj8 xj8Var2 = qj8Var3.t0;
                qj8 qj8Var4 = xj8Var2.n;
                if (qj8Var4 != null && (vj8Var = qj8Var4.a) != null && (qj8Var = xj8Var2.h) != null) {
                    vj8Var.a(qj8Var.h);
                    break;
                }
                break;
            default:
                jj8Var.e.d();
                break;
        }
    }
}
