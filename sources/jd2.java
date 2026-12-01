// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd2 implements vhc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ jd2(hx5 hx5Var, int i, long j, long j2, ov1 ov1Var, atb atbVar) {
        this.e = hx5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = ov1Var;
        this.g = atbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj3;
                atb atbVar = (atb) obj2;
                Integer num = (Integer) obj;
                ((hx5) obj4).v();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue != 0) {
                    pt7.n(i).H(j, num.intValue(), j2);
                    if (p31.a(ov1Var)) {
                        p31.z(ov1Var, 5, num.intValue(), atbVar).j();
                        break;
                    }
                } else {
                    if (fg7.s1(i).p2(j, j2, null)) {
                        pt7.n(i).G(j, j2, false);
                    }
                    if (p31.a(ov1Var)) {
                        p31.z(ov1Var, 4, num.intValue(), atbVar).j();
                        break;
                    }
                }
                break;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                wwa wwaVar = (wwa) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    qx7.v(tL_starGiftUnique, ue6.a0(null, null, 2131749573, str));
                    break;
                } else {
                    wwaVar.run();
                    j2b.v(i, false).O(tL_starGiftUnique.slug);
                    long j3 = this.c;
                    if (j3 == 0) {
                        j2b.v(i, false).M(this.d);
                        c D = c.D(i);
                        String str2 = tL_starGiftUnique.gift_address;
                        p45 p45Var = D.B;
                        gl.r(p45Var);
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
                            gl.e3(p45Var, jArr[i2]);
                        }
                        qx7.v(tL_starGiftUnique, ue6.a0(null, null, 2131749617, str));
                        break;
                    } else {
                        j2b.v(i, false).M(j3);
                        qx7.v(tL_starGiftUnique, ue6.a0(null, null, 2131749616, str, bh3.r(i, j3)));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ jd2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, wwa wwaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = wwaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
