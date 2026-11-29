// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a68 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ a68(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        n68 n68Var;
        i68 i68Var;
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                i68 i68Var2 = b68Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) i68Var2.N.get(num);
                i68Var2.L = starGift;
                p68 p68Var = i68Var2.q0;
                yf9 yf9Var = i68Var2.K;
                if (starGift != null) {
                    if (yf9Var != null) {
                        break;
                    }
                    i = ((e) p68Var).currentAccount;
                    yf9 yf9Var2 = new yf9(i, i68Var2.L.id, new a68(b68Var, (byte) 2));
                    yf9Var2.x = true;
                    i68Var2.K = yf9Var2;
                    yf9Var2.o(false);
                } else if (yf9Var != null) {
                    yf9Var.i();
                    i68Var2.K = null;
                }
                i68Var2.e();
                (p68Var.J.getCurrentPosition() == 1 ? p68Var.n : p68Var.h).d();
                break;
            case 1:
                i68 i68Var3 = b68Var.e;
                i68Var3.h = ((Integer) obj).intValue();
                i68Var3.r = null;
                i68Var3.s = null;
                i68Var3.J = null;
                i68Var3.j(true);
                i68Var3.i();
                i68Var3.f(true);
                h68 h68Var = i68Var3.E;
                if (h68Var != null) {
                    h68Var.invalidate();
                }
                p68 p68Var2 = i68Var3.q0;
                i68 i68Var4 = p68Var2.n;
                if (i68Var4 != null && (n68Var = i68Var4.a) != null && (i68Var = p68Var2.h) != null) {
                    n68Var.a(i68Var.h);
                    break;
                }
                break;
            default:
                b68Var.e.d();
                break;
        }
    }
}
