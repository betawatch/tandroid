// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class be2 implements mkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ be2(sy5 sy5Var, int i, long j, long j2, gw1 gw1Var, nvb nvbVar) {
        this.e = sy5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = gw1Var;
        this.g = nvbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj3;
                nvb nvbVar = (nvb) obj2;
                Integer num = (Integer) obj;
                ((sy5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue != 0) {
                    xv7.n(i).H(j, num.intValue(), j2);
                    if (h41.a(gw1Var)) {
                        h41.z(gw1Var, 5, num.intValue(), nvbVar).j();
                        break;
                    }
                } else {
                    if (qh7.s1(i).p2(j, j2, null)) {
                        xv7.n(i).G(j, j2, false);
                    }
                    if (h41.a(gw1Var)) {
                        h41.z(gw1Var, 4, num.intValue(), nvbVar).j();
                        break;
                    }
                }
                break;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                mza mzaVar = (mza) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    wz7.w(tL_starGiftUnique, fg6.a0(null, null, 2131749574, str));
                    break;
                } else {
                    mzaVar.run();
                    x4b.v(i, false).O(tL_starGiftUnique.slug);
                    long j3 = this.c;
                    if (j3 == 0) {
                        x4b.v(i, false).M(this.d);
                        c D = c.D(i);
                        String str2 = tL_starGiftUnique.gift_address;
                        z55 z55Var = D.B;
                        ul.r(z55Var);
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
                            ul.f3(z55Var, jArr[i2]);
                        }
                        wz7.w(tL_starGiftUnique, fg6.a0(null, null, 2131749618, str));
                        break;
                    } else {
                        x4b.v(i, false).M(j3);
                        wz7.w(tL_starGiftUnique, fg6.a0(null, null, 2131749617, str, ai3.r(i, j3)));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ be2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, mza mzaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = mzaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
