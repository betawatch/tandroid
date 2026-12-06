// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha8 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia8 b;

    public /* synthetic */ ha8(ia8 ia8Var, byte b) {
        this.a = b;
        this.b = ia8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        ua8 ua8Var;
        pa8 pa8Var;
        byte b = this.a;
        ia8 ia8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                pa8 pa8Var2 = ia8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) pa8Var2.N.get(num);
                pa8Var2.L = starGift;
                wa8 wa8Var = pa8Var2.q0;
                gk9 gk9Var = pa8Var2.K;
                if (starGift != null) {
                    if (gk9Var != null) {
                        break;
                    }
                    i = ((e) wa8Var).currentAccount;
                    gk9 gk9Var2 = new gk9(i, pa8Var2.L.id, new ha8(ia8Var, (byte) 2));
                    gk9Var2.x = true;
                    pa8Var2.K = gk9Var2;
                    gk9Var2.o(false);
                } else if (gk9Var != null) {
                    gk9Var.i();
                    pa8Var2.K = null;
                }
                pa8Var2.e();
                (wa8Var.J.getCurrentPosition() == 1 ? wa8Var.n : wa8Var.h).d();
                break;
            case 1:
                pa8 pa8Var3 = ia8Var.e;
                pa8Var3.h = ((Integer) obj).intValue();
                pa8Var3.r = null;
                pa8Var3.s = null;
                pa8Var3.J = null;
                pa8Var3.j(true);
                pa8Var3.i();
                pa8Var3.f(true);
                oa8 oa8Var = pa8Var3.E;
                if (oa8Var != null) {
                    oa8Var.invalidate();
                }
                wa8 wa8Var2 = pa8Var3.q0;
                pa8 pa8Var4 = wa8Var2.n;
                if (pa8Var4 != null && (ua8Var = pa8Var4.a) != null && (pa8Var = wa8Var2.h) != null) {
                    ua8Var.a(pa8Var.h);
                    break;
                }
                break;
            default:
                ia8Var.e.d();
                break;
        }
    }
}
