// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa8 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba8 b;

    public /* synthetic */ aa8(ba8 ba8Var, byte b) {
        this.a = b;
        this.b = ba8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (r4.b.contains(java.lang.Long.valueOf(r9.id)) == false) goto L28;
     */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        na8 na8Var;
        ia8 ia8Var;
        byte b = this.a;
        ba8 ba8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                ia8 ia8Var2 = ba8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) ia8Var2.N.get(num);
                ia8Var2.L = starGift;
                pa8 pa8Var = ia8Var2.q0;
                vj9 vj9Var = ia8Var2.K;
                if (starGift != null) {
                    if (vj9Var != null) {
                        break;
                    }
                    i = ((e) pa8Var).currentAccount;
                    vj9 vj9Var2 = new vj9(i, ia8Var2.L.id, new aa8(ba8Var, (byte) 2));
                    vj9Var2.x = true;
                    ia8Var2.K = vj9Var2;
                    vj9Var2.o(false);
                } else if (vj9Var != null) {
                    vj9Var.i();
                    ia8Var2.K = null;
                }
                ia8Var2.e();
                (pa8Var.J.getCurrentPosition() == 1 ? pa8Var.n : pa8Var.h).d();
                break;
            case 1:
                ia8 ia8Var3 = ba8Var.e;
                ia8Var3.h = ((Integer) obj).intValue();
                ia8Var3.r = null;
                ia8Var3.s = null;
                ia8Var3.J = null;
                ia8Var3.j(true);
                ia8Var3.i();
                ia8Var3.f(true);
                ha8 ha8Var = ia8Var3.E;
                if (ha8Var != null) {
                    ha8Var.invalidate();
                }
                pa8 pa8Var2 = ia8Var3.q0;
                ia8 ia8Var4 = pa8Var2.n;
                if (ia8Var4 != null && (na8Var = ia8Var4.a) != null && (ia8Var = pa8Var2.h) != null) {
                    na8Var.a(ia8Var.h);
                    break;
                }
                break;
            default:
                ba8Var.e.d();
                break;
        }
    }
}
