// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r58 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s58 b;

    public /* synthetic */ r58(s58 s58Var, byte b) {
        this.a = b;
        this.b = s58Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // gfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        e68 e68Var;
        z58 z58Var;
        byte b = this.a;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                z58 z58Var2 = s58Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) z58Var2.N.get(num);
                z58Var2.L = starGift;
                g68 g68Var = z58Var2.q0;
                of9 of9Var = z58Var2.K;
                if (starGift != null) {
                    if (of9Var != null) {
                        break;
                    }
                    i = ((e) g68Var).currentAccount;
                    of9 of9Var2 = new of9(i, z58Var2.L.id, new r58(s58Var, (byte) 2));
                    of9Var2.x = true;
                    z58Var2.K = of9Var2;
                    of9Var2.o(false);
                } else if (of9Var != null) {
                    of9Var.i();
                    z58Var2.K = null;
                }
                z58Var2.e();
                (g68Var.J.getCurrentPosition() == 1 ? g68Var.n : g68Var.h).d();
                break;
            case 1:
                z58 z58Var3 = s58Var.e;
                z58Var3.h = ((Integer) obj).intValue();
                z58Var3.r = null;
                z58Var3.s = null;
                z58Var3.J = null;
                z58Var3.j(true);
                z58Var3.i();
                z58Var3.f(true);
                y58 y58Var = z58Var3.E;
                if (y58Var != null) {
                    y58Var.invalidate();
                }
                g68 g68Var2 = z58Var3.q0;
                z58 z58Var4 = g68Var2.n;
                if (z58Var4 != null && (e68Var = z58Var4.a) != null && (z58Var = g68Var2.h) != null) {
                    e68Var.a(z58Var.h);
                    break;
                }
                break;
            default:
                s58Var.e.d();
                break;
        }
    }
}
