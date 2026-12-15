// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic8 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc8 b;

    public /* synthetic */ ic8(jc8 jc8Var, byte b) {
        this.a = b;
        this.b = jc8Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        int i;
        vc8 vc8Var;
        qc8 qc8Var;
        byte b = this.a;
        jc8 jc8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                qc8 qc8Var2 = jc8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) qc8Var2.N.get(num);
                qc8Var2.L = starGift;
                xc8 xc8Var = qc8Var2.q0;
                xl9 xl9Var = qc8Var2.K;
                if (starGift == null) {
                    if (xl9Var != null) {
                        xl9Var.i();
                        qc8Var2.K = null;
                    }
                } else if (xl9Var == null || !xl9Var.k(starGift.id)) {
                    i = ((e) xc8Var).currentAccount;
                    xl9 xl9Var2 = new xl9(i, qc8Var2.L.id, new ic8(jc8Var, (byte) 2));
                    xl9Var2.w = true;
                    qc8Var2.K = xl9Var2;
                    xl9Var2.q(false);
                }
                qc8Var2.e();
                (xc8Var.J.getCurrentPosition() == 1 ? xc8Var.n : xc8Var.h).d();
                break;
            case 1:
                qc8 qc8Var3 = jc8Var.e;
                qc8Var3.h = ((Integer) obj).intValue();
                qc8Var3.r = null;
                qc8Var3.s = null;
                qc8Var3.J = null;
                qc8Var3.j(true);
                qc8Var3.i();
                qc8Var3.f(true);
                pc8 pc8Var = qc8Var3.E;
                if (pc8Var != null) {
                    pc8Var.invalidate();
                }
                xc8 xc8Var2 = qc8Var3.q0;
                qc8 qc8Var4 = xc8Var2.n;
                if (qc8Var4 != null && (vc8Var = qc8Var4.a) != null && (qc8Var = xc8Var2.h) != null) {
                    vc8Var.a(qc8Var.h);
                    break;
                }
                break;
            default:
                jc8Var.e.d();
                break;
        }
    }
}
