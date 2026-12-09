// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge2 implements glc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ge2(wz5 wz5Var, int i, long j, long j2, kw1 kw1Var, iwb iwbVar) {
        this.e = wz5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = kw1Var;
        this.g = iwbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) obj3;
                iwb iwbVar = (iwb) obj2;
                Integer num = (Integer) obj;
                ((wz5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue != 0) {
                    cx7.n(i).H(j, num.intValue(), j2);
                    if (m41.a(kw1Var)) {
                        m41.z(kw1Var, 5, num.intValue(), iwbVar).j();
                        break;
                    }
                } else {
                    if (xi7.s1(i).p2(j, j2, null)) {
                        cx7.n(i).G(j, j2, false);
                    }
                    if (m41.a(kw1Var)) {
                        m41.z(kw1Var, 4, num.intValue(), iwbVar).j();
                        break;
                    }
                }
                break;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                i0b i0bVar = (i0b) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    b18.w(tL_starGiftUnique, kh6.a0(null, null, 2131749565, str));
                    break;
                } else {
                    i0bVar.run();
                    s5b.v(i, false).O(tL_starGiftUnique.slug);
                    long j3 = this.c;
                    if (j3 == 0) {
                        s5b.v(i, false).M(this.d);
                        c D = c.D(i);
                        String str2 = tL_starGiftUnique.gift_address;
                        d75 d75Var = D.B;
                        bm.r(d75Var);
                        D.y = str2;
                        D.z = null;
                        D.A = 0;
                        D.B().d();
                        D.H().h();
                        D.M();
                        int i2 = D.A;
                        long[] jArr = c.U;
                        if (i2 < 7) {
                            D.A = i2 + 1;
                            bm.g3(d75Var, jArr[i2]);
                        }
                        b18.w(tL_starGiftUnique, kh6.a0(null, null, 2131749609, str));
                        break;
                    } else {
                        s5b.v(i, false).M(j3);
                        b18.w(tL_starGiftUnique, kh6.a0(null, null, 2131749608, str, gi3.r(i, j3)));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ ge2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, i0b i0bVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = i0bVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
