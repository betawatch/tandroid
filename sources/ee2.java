// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee2 implements xkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ee2(uz5 uz5Var, int i, long j, long j2, hw1 hw1Var, ewb ewbVar) {
        this.e = uz5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = hw1Var;
        this.g = ewbVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj3;
                ewb ewbVar = (ewb) obj2;
                Integer num = (Integer) obj;
                ((uz5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue != 0) {
                    pw7.n(i).H(j, num.intValue(), j2);
                    if (m41.a(hw1Var)) {
                        m41.z(hw1Var, 5, num.intValue(), ewbVar).j();
                        break;
                    }
                } else {
                    if (li7.s1(i).p2(j, j2, null)) {
                        pw7.n(i).G(j, j2, false);
                    }
                    if (m41.a(hw1Var)) {
                        m41.z(hw1Var, 4, num.intValue(), ewbVar).j();
                        break;
                    }
                }
                break;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                b0b b0bVar = (b0b) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    q08.x(tL_starGiftUnique, jh6.a0(null, null, 2131749560, str));
                    break;
                } else {
                    b0bVar.run();
                    o5b.v(i, false).O(tL_starGiftUnique.slug);
                    long j3 = this.c;
                    if (j3 == 0) {
                        o5b.v(i, false).M(this.d);
                        c D = c.D(i);
                        String str2 = tL_starGiftUnique.gift_address;
                        d75 d75Var = D.B;
                        am.r(d75Var);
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
                            am.g3(d75Var, jArr[i2]);
                        }
                        q08.x(tL_starGiftUnique, jh6.a0(null, null, 2131749604, str));
                        break;
                    } else {
                        o5b.v(i, false).M(j3);
                        q08.x(tL_starGiftUnique, jh6.a0(null, null, 2131749603, str, fi3.r(i, j3)));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ ee2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, b0b b0bVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = b0bVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
