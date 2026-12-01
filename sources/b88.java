// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b88 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c88 b;

    public /* synthetic */ b88(c88 c88Var, byte b) {
        this.a = b;
        this.b = c88Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // shc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        o88 o88Var;
        j88 j88Var;
        byte b = this.a;
        c88 c88Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                j88 j88Var2 = c88Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) j88Var2.N.get(num);
                j88Var2.L = starGift;
                q88 q88Var = j88Var2.q0;
                zh9 zh9Var = j88Var2.K;
                if (starGift != null) {
                    if (zh9Var != null) {
                        break;
                    }
                    i = ((e) q88Var).currentAccount;
                    zh9 zh9Var2 = new zh9(i, j88Var2.L.id, new b88(c88Var, (byte) 2));
                    zh9Var2.x = true;
                    j88Var2.K = zh9Var2;
                    zh9Var2.o(false);
                } else if (zh9Var != null) {
                    zh9Var.i();
                    j88Var2.K = null;
                }
                j88Var2.e();
                (q88Var.J.getCurrentPosition() == 1 ? q88Var.n : q88Var.h).d();
                break;
            case 1:
                j88 j88Var3 = c88Var.e;
                j88Var3.h = ((Integer) obj).intValue();
                j88Var3.r = null;
                j88Var3.s = null;
                j88Var3.J = null;
                j88Var3.j(true);
                j88Var3.i();
                j88Var3.f(true);
                i88 i88Var = j88Var3.E;
                if (i88Var != null) {
                    i88Var.invalidate();
                }
                q88 q88Var2 = j88Var3.q0;
                j88 j88Var4 = q88Var2.n;
                if (j88Var4 != null && (o88Var = j88Var4.a) != null && (j88Var = q88Var2.h) != null) {
                    o88Var.a(j88Var.h);
                    break;
                }
                break;
            default:
                c88Var.e.d();
                break;
        }
    }
}
