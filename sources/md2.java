// default package

import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class md2 implements rfc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ md2(bw5 bw5Var, int i, long j, long j2, zv1 zv1Var, wqb wqbVar) {
        this.e = bw5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = zv1Var;
        this.g = wqbVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.b;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj3;
                wqb wqbVar = (wqb) obj2;
                Integer num = (Integer) obj;
                ((bw5) obj4).u();
                int intValue = num.intValue();
                long j = this.c;
                long j2 = this.d;
                if (intValue != 0) {
                    nr7.n(i).H(j, num.intValue(), j2);
                    if (d41.a(zv1Var)) {
                        d41.z(zv1Var, 5, num.intValue(), wqbVar).j();
                        break;
                    }
                } else {
                    if (ye7.t1(i).q2(j, j2, null)) {
                        nr7.n(i).G(j, j2, false);
                    }
                    if (d41.a(zv1Var)) {
                        d41.z(zv1Var, 4, num.intValue(), wqbVar).j();
                        break;
                    }
                }
                break;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str = (String) obj3;
                sua suaVar = (sua) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    nv7.v(tL_starGiftUnique, nd6.a0(null, null, 2131749549, str));
                    break;
                } else {
                    suaVar.run();
                    e0b.v(i, false).O(tL_starGiftUnique.slug);
                    long j3 = this.c;
                    if (j3 == 0) {
                        e0b.v(i, false).M(this.d);
                        c C = c.C(i);
                        String str2 = tL_starGiftUnique.gift_address;
                        s35 s35Var = C.B;
                        hm.r(s35Var);
                        C.y = str2;
                        C.z = null;
                        C.A = 0;
                        C.A().d();
                        C.G().g();
                        C.J();
                        int i2 = C.A;
                        long[] jArr = c.U;
                        if (i2 < 7) {
                            C.A = i2 + 1;
                            hm.d3(s35Var, jArr[i2]);
                        }
                        nv7.v(tL_starGiftUnique, nd6.a0(null, null, 2131749593, str));
                        break;
                    } else {
                        e0b.v(i, false).M(j3);
                        nv7.v(tL_starGiftUnique, nd6.a0(null, null, 2131749592, str, fh3.r(i, j3)));
                        break;
                    }
                }
        }
    }

    public /* synthetic */ md2(TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, sua suaVar, int i, long j, long j2) {
        this.e = tL_starGiftUnique;
        this.f = str;
        this.g = suaVar;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
