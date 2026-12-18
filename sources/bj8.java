// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj8 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj8 b;

    public /* synthetic */ bj8(cj8 cj8Var, byte b) {
        this.a = b;
        this.b = cj8Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        int i;
        oj8 oj8Var;
        jj8 jj8Var;
        byte b = this.a;
        cj8 cj8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                jj8 jj8Var2 = cj8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) jj8Var2.Q.get(num);
                jj8Var2.O = starGift;
                qj8 qj8Var = jj8Var2.t0;
                ys9 ys9Var = jj8Var2.N;
                if (starGift == null) {
                    if (ys9Var != null) {
                        ys9Var.i();
                        jj8Var2.N = null;
                    }
                } else if (ys9Var == null || !ys9Var.k(starGift.id)) {
                    i = ((e) qj8Var).currentAccount;
                    ys9 ys9Var2 = new ys9(i, jj8Var2.O.id, new bj8(cj8Var, (byte) 2));
                    ys9Var2.x = true;
                    jj8Var2.N = ys9Var2;
                    ys9Var2.q(false);
                }
                jj8Var2.e();
                (qj8Var.M.getCurrentPosition() == 1 ? qj8Var.n : qj8Var.h).d();
                break;
            case 1:
                jj8 jj8Var3 = cj8Var.e;
                jj8Var3.h = ((Integer) obj).intValue();
                jj8Var3.r = null;
                jj8Var3.s = null;
                jj8Var3.M = null;
                jj8Var3.j(true);
                jj8Var3.i();
                jj8Var3.f(true);
                ij8 ij8Var = jj8Var3.H;
                if (ij8Var != null) {
                    ij8Var.invalidate();
                }
                qj8 qj8Var2 = jj8Var3.t0;
                jj8 jj8Var4 = qj8Var2.n;
                if (jj8Var4 != null && (oj8Var = jj8Var4.a) != null && (jj8Var = qj8Var2.h) != null) {
                    oj8Var.a(jj8Var.h);
                    break;
                }
                break;
            default:
                cj8Var.e.d();
                break;
        }
    }
}
