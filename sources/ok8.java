// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok8 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk8 b;

    public /* synthetic */ ok8(pk8 pk8Var, byte b) {
        this.a = b;
        this.b = pk8Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        int i;
        bl8 bl8Var;
        wk8 wk8Var;
        byte b = this.a;
        pk8 pk8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                wk8 wk8Var2 = pk8Var.e;
                TL_stars.StarGift starGift = num.intValue() == 0 ? null : (TL_stars.StarGift) wk8Var2.Q.get(num);
                wk8Var2.O = starGift;
                dl8 dl8Var = wk8Var2.t0;
                pu9 pu9Var = wk8Var2.N;
                if (starGift == null) {
                    if (pu9Var != null) {
                        pu9Var.i();
                        wk8Var2.N = null;
                    }
                } else if (pu9Var == null || !pu9Var.k(starGift.id)) {
                    i = ((e) dl8Var).currentAccount;
                    pu9 pu9Var2 = new pu9(i, wk8Var2.O.id, new ok8(pk8Var, (byte) 2));
                    pu9Var2.x = true;
                    wk8Var2.N = pu9Var2;
                    pu9Var2.q(false);
                }
                wk8Var2.e();
                (dl8Var.M.getCurrentPosition() == 1 ? dl8Var.n : dl8Var.h).d();
                break;
            case 1:
                wk8 wk8Var3 = pk8Var.e;
                wk8Var3.h = ((Integer) obj).intValue();
                wk8Var3.r = null;
                wk8Var3.s = null;
                wk8Var3.M = null;
                wk8Var3.j(true);
                wk8Var3.i();
                wk8Var3.f(true);
                vk8 vk8Var = wk8Var3.H;
                if (vk8Var != null) {
                    vk8Var.invalidate();
                }
                dl8 dl8Var2 = wk8Var3.t0;
                wk8 wk8Var4 = dl8Var2.n;
                if (wk8Var4 != null && (bl8Var = wk8Var4.a) != null && (wk8Var = dl8Var2.h) != null) {
                    bl8Var.a(wk8Var.h);
                    break;
                }
                break;
            default:
                pk8Var.e.d();
                break;
        }
    }
}
