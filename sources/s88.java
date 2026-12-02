// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s88 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t88 b;

    public /* synthetic */ s88(t88 t88Var, byte b) {
        this.a = b;
        this.b = t88Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        f98 f98Var;
        a98 a98Var;
        byte b = this.a;
        t88 t88Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                a98 a98Var2 = t88Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) a98Var2.N.get(num);
                a98Var2.L = starGift;
                h98 h98Var = a98Var2.q0;
                pi9 pi9Var = a98Var2.K;
                if (starGift != null) {
                    if (pi9Var != null) {
                        break;
                    }
                    i = ((e) h98Var).currentAccount;
                    pi9 pi9Var2 = new pi9(i, a98Var2.L.id, new s88(t88Var, (byte) 2));
                    pi9Var2.x = true;
                    a98Var2.K = pi9Var2;
                    pi9Var2.o(false);
                } else if (pi9Var != null) {
                    pi9Var.i();
                    a98Var2.K = null;
                }
                a98Var2.e();
                (h98Var.J.getCurrentPosition() == 1 ? h98Var.n : h98Var.h).d();
                break;
            case 1:
                a98 a98Var3 = t88Var.e;
                a98Var3.h = ((Integer) obj).intValue();
                a98Var3.r = null;
                a98Var3.s = null;
                a98Var3.J = null;
                a98Var3.j(true);
                a98Var3.i();
                a98Var3.f(true);
                z88 z88Var = a98Var3.E;
                if (z88Var != null) {
                    z88Var.invalidate();
                }
                h98 h98Var2 = a98Var3.q0;
                a98 a98Var4 = h98Var2.n;
                if (a98Var4 != null && (f98Var = a98Var4.a) != null && (a98Var = h98Var2.h) != null) {
                    f98Var.a(a98Var.h);
                    break;
                }
                break;
            default:
                t88Var.e.d();
                break;
        }
    }
}
