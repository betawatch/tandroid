// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rga {
    public final /* synthetic */ byte a;
    public final List b;
    public final m4e[] c;
    public final s35 d;

    public rga(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new m4e[list.size()];
                s35 s35Var = new s35(new tjd((Object) this, (byte) 17));
                this.d = s35Var;
                s35Var.o(3);
                break;
            default:
                this.b = list;
                this.c = new m4e[list.size()];
                this.d = new s35(new uj9((Object) this, (byte) 28));
                break;
        }
    }

    public final void a(long j, td8 td8Var) {
        if (td8Var.a() >= 9) {
            int m = td8Var.m();
            int m2 = td8Var.m();
            int A = td8Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, td8Var);
            }
        }
    }

    public final void b(nf4 nf4Var, j9e j9eVar) {
        byte b = this.a;
        List list = this.b;
        m4e[] m4eVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < m4eVarArr.length; i++) {
                    j9eVar.a();
                    j9eVar.b();
                    m4e D0 = nf4Var.D0(j9eVar.d, 3);
                    bx4 bx4Var = (bx4) list.get(i);
                    String str = bx4Var.t;
                    v2h.h("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = bx4Var.a;
                    if (str2 == null) {
                        j9eVar.b();
                        str2 = j9eVar.e;
                    }
                    ax4 ax4Var = new ax4();
                    ax4Var.a = str2;
                    ax4Var.r = ht7.n("video/mp2t");
                    ax4Var.s = ht7.n(str);
                    ax4Var.e = bx4Var.e;
                    ax4Var.d = bx4Var.d;
                    ax4Var.S = bx4Var.T;
                    ax4Var.v = bx4Var.w;
                    uwb.t(ax4Var, D0);
                    m4eVarArr[i] = D0;
                }
                break;
            default:
                for (int i2 = 0; i2 < m4eVarArr.length; i2++) {
                    j9eVar.a();
                    j9eVar.b();
                    m4e D02 = nf4Var.D0(j9eVar.d, 3);
                    bx4 bx4Var2 = (bx4) list.get(i2);
                    String str3 = bx4Var2.t;
                    v2h.h("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    ax4 ax4Var2 = new ax4();
                    j9eVar.b();
                    ax4Var2.a = j9eVar.e;
                    ax4Var2.r = ht7.n("video/mp2t");
                    ax4Var2.s = ht7.n(str3);
                    ax4Var2.e = bx4Var2.e;
                    ax4Var2.d = bx4Var2.d;
                    ax4Var2.S = bx4Var2.T;
                    ax4Var2.v = bx4Var2.w;
                    uwb.t(ax4Var2, D02);
                    m4eVarArr[i2] = D02;
                }
                break;
        }
    }
}
