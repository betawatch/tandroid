// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r88 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s88 b;

    public /* synthetic */ r88(s88 s88Var, byte b) {
        this.a = b;
        this.b = s88Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // pic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        e98 e98Var;
        z88 z88Var;
        byte b = this.a;
        s88 s88Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                z88 z88Var2 = s88Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) z88Var2.N.get(num);
                z88Var2.L = starGift;
                g98 g98Var = z88Var2.q0;
                oi9 oi9Var = z88Var2.K;
                if (starGift != null) {
                    if (oi9Var != null) {
                        break;
                    }
                    i = ((e) g98Var).currentAccount;
                    oi9 oi9Var2 = new oi9(i, z88Var2.L.id, new r88(s88Var, (byte) 2));
                    oi9Var2.x = true;
                    z88Var2.K = oi9Var2;
                    oi9Var2.o(false);
                } else if (oi9Var != null) {
                    oi9Var.i();
                    z88Var2.K = null;
                }
                z88Var2.e();
                (g98Var.J.getCurrentPosition() == 1 ? g98Var.n : g98Var.h).d();
                break;
            case 1:
                z88 z88Var3 = s88Var.e;
                z88Var3.h = ((Integer) obj).intValue();
                z88Var3.r = null;
                z88Var3.s = null;
                z88Var3.J = null;
                z88Var3.j(true);
                z88Var3.i();
                z88Var3.f(true);
                y88 y88Var = z88Var3.E;
                if (y88Var != null) {
                    y88Var.invalidate();
                }
                g98 g98Var2 = z88Var3.q0;
                z88 z88Var4 = g98Var2.n;
                if (z88Var4 != null && (e98Var = z88Var4.a) != null && (z88Var = g98Var2.h) != null) {
                    e98Var.a(z88Var.h);
                    break;
                }
                break;
            default:
                s88Var.e.d();
                break;
        }
    }
}
