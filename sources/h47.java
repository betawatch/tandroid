// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class h47 implements u47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;

    public /* synthetic */ h47(v47 v47Var, hb9 hb9Var) {
        this.a = (byte) 1;
        this.b = v47Var;
    }

    @Override // u47
    public final void a(c37 c37Var) {
        byte b = this.a;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                v47Var.j.m(c37Var);
                break;
            case 1:
                d47 d47Var = v47Var.j;
                d47Var.t();
                if (d47Var.t.S0() != null) {
                    dm5 dm5Var = d47Var.e;
                    d47Var.q(c37Var);
                    dm5Var.getClass();
                    bmh.c(new mia(-6));
                    break;
                }
                break;
            case 2:
                d47 d47Var2 = v47Var.j;
                d47Var2.t();
                d47Var2.t.S();
                break;
            case 3:
                d47 d47Var3 = v47Var.j;
                d47Var3.t();
                d47Var3.t.C();
                break;
            case 4:
                d47 d47Var4 = v47Var.j;
                d47Var4.t();
                d47Var4.t.L0();
                break;
            case 5:
                d47 d47Var5 = v47Var.j;
                d47Var5.t();
                d47Var5.t.K0();
                break;
            case 6:
                d47 d47Var6 = v47Var.j;
                d47Var6.getClass();
                su5 c = bmh.c(Boolean.TRUE);
                z37 z37Var = new z37(d47Var6, c37Var, true);
                c.b(new zx4((Object) c, (Object) z37Var, (byte) 0), new ig2(d47Var6, (byte) 2));
                break;
            case 7:
                d47 d47Var7 = v47Var.j;
                d47Var7.t();
                d47Var7.t.a();
                break;
            case 8:
                d47 d47Var8 = v47Var.j;
                d47Var8.t();
                d47Var8.t.stop();
                break;
            case 9:
                d47 d47Var9 = v47Var.j;
                d47Var9.t();
                ap8 ap8Var = d47Var9.t;
                if (!t7f.i0(ap8Var, d47Var9.p)) {
                    if (ap8Var != null && ap8Var.m0(1)) {
                        ap8Var.b();
                        break;
                    }
                } else {
                    t7f.N(ap8Var);
                    break;
                }
                break;
            case 10:
                d47 d47Var10 = v47Var.j;
                d47Var10.t();
                d47Var10.t.J0();
                break;
            case 11:
                d47 d47Var11 = v47Var.j;
                d47Var11.t();
                d47Var11.t.d0();
                break;
            default:
                d47 d47Var12 = v47Var.j;
                d47Var12.t();
                ap8 ap8Var2 = d47Var12.t;
                String str = t7f.a;
                if (ap8Var2 != null && ap8Var2.m0(1)) {
                    ap8Var2.b();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ h47(v47 v47Var, byte b) {
        this.a = b;
        this.b = v47Var;
    }

    public /* synthetic */ h47(v47 v47Var, nha nhaVar, Bundle bundle) {
        this.a = (byte) 0;
        this.b = v47Var;
    }
}
