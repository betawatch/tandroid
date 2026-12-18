// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class aa7 implements ma7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na7 b;

    public /* synthetic */ aa7(na7 na7Var, ti9 ti9Var) {
        this.a = (byte) 1;
        this.b = na7Var;
    }

    @Override // ma7
    public final void a(v87 v87Var) {
        byte b = this.a;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                na7Var.j.m(v87Var);
                break;
            case 1:
                w97 w97Var = na7Var.j;
                w97Var.t();
                if (w97Var.t.S0() != null) {
                    e4g e4gVar = w97Var.e;
                    w97Var.q(v87Var);
                    e4gVar.getClass();
                    l9f.c(new lra(-6));
                    break;
                }
                break;
            case 2:
                w97 w97Var2 = na7Var.j;
                w97Var2.t();
                w97Var2.t.S();
                break;
            case 3:
                w97 w97Var3 = na7Var.j;
                w97Var3.t();
                w97Var3.t.C();
                break;
            case 4:
                w97 w97Var4 = na7Var.j;
                w97Var4.t();
                w97Var4.t.L0();
                break;
            case 5:
                w97 w97Var5 = na7Var.j;
                w97Var5.t();
                w97Var5.t.K0();
                break;
            case 6:
                w97 w97Var6 = na7Var.j;
                w97Var6.getClass();
                jz5 c = l9f.c(Boolean.TRUE);
                s97 s97Var = new s97(w97Var6, v87Var, true);
                c.b(new a15((Object) c, (Object) s97Var, (byte) 0), new zh2(w97Var6, (byte) 2));
                break;
            case 7:
                w97 w97Var7 = na7Var.j;
                w97Var7.t();
                w97Var7.t.d();
                break;
            case 8:
                w97 w97Var8 = na7Var.j;
                w97Var8.t();
                w97Var8.t.stop();
                break;
            case 9:
                w97 w97Var9 = na7Var.j;
                w97Var9.t();
                cw8 cw8Var = w97Var9.t;
                if (!ovc.i0(cw8Var, w97Var9.p)) {
                    if (cw8Var != null && cw8Var.m0(1)) {
                        cw8Var.a();
                        break;
                    }
                } else {
                    ovc.N(cw8Var);
                    break;
                }
                break;
            case 10:
                w97 w97Var10 = na7Var.j;
                w97Var10.t();
                w97Var10.t.J0();
                break;
            case 11:
                w97 w97Var11 = na7Var.j;
                w97Var11.t();
                w97Var11.t.d0();
                break;
            default:
                w97 w97Var12 = na7Var.j;
                w97Var12.t();
                cw8 cw8Var2 = w97Var12.t;
                String str = ovc.a;
                if (cw8Var2 != null && cw8Var2.m0(1)) {
                    cw8Var2.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ aa7(na7 na7Var, byte b) {
        this.a = b;
        this.b = na7Var;
    }

    public /* synthetic */ aa7(na7 na7Var, mqa mqaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = na7Var;
    }
}
