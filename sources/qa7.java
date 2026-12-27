// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qa7 implements db7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb7 b;

    public /* synthetic */ qa7(eb7 eb7Var, ij9 ij9Var) {
        this.a = (byte) 1;
        this.b = eb7Var;
    }

    @Override // db7
    public final void a(l97 l97Var) {
        byte b = this.a;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                eb7Var.j.m(l97Var);
                break;
            case 1:
                ma7 ma7Var = eb7Var.j;
                ma7Var.t();
                if (ma7Var.t.S0() != null) {
                    hoh hohVar = ma7Var.e;
                    ma7Var.q(l97Var);
                    hohVar.getClass();
                    wtg.c(new vra(-6));
                    break;
                }
                break;
            case 2:
                ma7 ma7Var2 = eb7Var.j;
                ma7Var2.t();
                ma7Var2.t.S();
                break;
            case 3:
                ma7 ma7Var3 = eb7Var.j;
                ma7Var3.t();
                ma7Var3.t.C();
                break;
            case 4:
                ma7 ma7Var4 = eb7Var.j;
                ma7Var4.t();
                ma7Var4.t.L0();
                break;
            case 5:
                ma7 ma7Var5 = eb7Var.j;
                ma7Var5.t();
                ma7Var5.t.K0();
                break;
            case 6:
                ma7 ma7Var6 = eb7Var.j;
                ma7Var6.getClass();
                g06 c = wtg.c(Boolean.TRUE);
                ia7 ia7Var = new ia7(ma7Var6, l97Var, true);
                c.b(new y15((Object) c, (Object) ia7Var, (byte) 0), new ti2(ma7Var6, (byte) 2));
                break;
            case 7:
                ma7 ma7Var7 = eb7Var.j;
                ma7Var7.t();
                ma7Var7.t.d();
                break;
            case 8:
                ma7 ma7Var8 = eb7Var.j;
                ma7Var8.t();
                ma7Var8.t.stop();
                break;
            case 9:
                ma7 ma7Var9 = eb7Var.j;
                ma7Var9.t();
                kw8 kw8Var = ma7Var9.t;
                if (!ufe.i0(kw8Var, ma7Var9.p)) {
                    if (kw8Var != null && kw8Var.m0(1)) {
                        kw8Var.b();
                        break;
                    }
                } else {
                    ufe.N(kw8Var);
                    break;
                }
                break;
            case 10:
                ma7 ma7Var10 = eb7Var.j;
                ma7Var10.t();
                ma7Var10.t.J0();
                break;
            case 11:
                ma7 ma7Var11 = eb7Var.j;
                ma7Var11.t();
                ma7Var11.t.d0();
                break;
            default:
                ma7 ma7Var12 = eb7Var.j;
                ma7Var12.t();
                kw8 kw8Var2 = ma7Var12.t;
                String str = ufe.a;
                if (kw8Var2 != null && kw8Var2.m0(1)) {
                    kw8Var2.b();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qa7(eb7 eb7Var, byte b) {
        this.a = b;
        this.b = eb7Var;
    }

    public /* synthetic */ qa7(eb7 eb7Var, wqa wqaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = eb7Var;
    }
}
