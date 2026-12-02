// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c88 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d88 b;

    public /* synthetic */ c88(d88 d88Var, byte b) {
        this.a = b;
        this.b = d88Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        p88 p88Var;
        k88 k88Var;
        byte b = this.a;
        d88 d88Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                k88 k88Var2 = d88Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) k88Var2.N.get(num);
                k88Var2.L = starGift;
                r88 r88Var = k88Var2.q0;
                zh9 zh9Var = k88Var2.K;
                if (starGift != null) {
                    if (zh9Var != null) {
                        break;
                    }
                    i = ((e) r88Var).currentAccount;
                    zh9 zh9Var2 = new zh9(i, k88Var2.L.id, new c88(d88Var, (byte) 2));
                    zh9Var2.x = true;
                    k88Var2.K = zh9Var2;
                    zh9Var2.o(false);
                } else if (zh9Var != null) {
                    zh9Var.i();
                    k88Var2.K = null;
                }
                k88Var2.e();
                (r88Var.J.getCurrentPosition() == 1 ? r88Var.n : r88Var.h).d();
                break;
            case 1:
                k88 k88Var3 = d88Var.e;
                k88Var3.h = ((Integer) obj).intValue();
                k88Var3.r = null;
                k88Var3.s = null;
                k88Var3.J = null;
                k88Var3.j(true);
                k88Var3.i();
                k88Var3.f(true);
                j88 j88Var = k88Var3.E;
                if (j88Var != null) {
                    j88Var.invalidate();
                }
                r88 r88Var2 = k88Var3.q0;
                k88 k88Var4 = r88Var2.n;
                if (k88Var4 != null && (p88Var = k88Var4.a) != null && (k88Var = r88Var2.h) != null) {
                    p88Var.a(k88Var.h);
                    break;
                }
                break;
            default:
                d88Var.e.d();
                break;
        }
    }
}
