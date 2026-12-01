// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class i4a {
    public final /* synthetic */ byte a;
    public final List b;
    public final a7c[] c;
    public final pw4 d;

    public i4a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new a7c[list.size()];
                pw4 pw4Var = new pw4(new yxb(this, (byte) 7));
                this.d = pw4Var;
                pw4Var.o(3);
                break;
            default:
                this.b = list;
                this.c = new a7c[list.size()];
                this.d = new pw4(new fg9(this, (byte) 24));
                break;
        }
    }

    public final void a(long j, m28 m28Var) {
        if (m28Var.a() >= 9) {
            int m = m28Var.m();
            int m2 = m28Var.m();
            int A = m28Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, m28Var);
            }
        }
    }

    public final void b(n94 n94Var, nbc nbcVar) {
        byte b = this.a;
        List list = this.b;
        a7c[] a7cVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < a7cVarArr.length; i++) {
                    nbcVar.a();
                    nbcVar.b();
                    a7c c0 = n94Var.c0(nbcVar.d, 3);
                    kq4 kq4Var = (kq4) list.get(i);
                    String str = kq4Var.t;
                    x1f.h("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = kq4Var.a;
                    if (str2 == null) {
                        nbcVar.b();
                        str2 = nbcVar.e;
                    }
                    jq4 jq4Var = new jq4();
                    jq4Var.a = str2;
                    jq4Var.r = pj7.n("video/mp2t");
                    jq4Var.s = pj7.n(str);
                    jq4Var.e = kq4Var.e;
                    jq4Var.d = kq4Var.d;
                    jq4Var.S = kq4Var.T;
                    jq4Var.v = kq4Var.w;
                    nsb.w(jq4Var, c0);
                    a7cVarArr[i] = c0;
                }
                break;
            default:
                for (int i2 = 0; i2 < a7cVarArr.length; i2++) {
                    nbcVar.a();
                    nbcVar.b();
                    a7c c02 = n94Var.c0(nbcVar.d, 3);
                    kq4 kq4Var2 = (kq4) list.get(i2);
                    String str3 = kq4Var2.t;
                    x1f.h("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    jq4 jq4Var2 = new jq4();
                    nbcVar.b();
                    jq4Var2.a = nbcVar.e;
                    jq4Var2.r = pj7.n("video/mp2t");
                    jq4Var2.s = pj7.n(str3);
                    jq4Var2.e = kq4Var2.e;
                    jq4Var2.d = kq4Var2.d;
                    jq4Var2.S = kq4Var2.T;
                    jq4Var2.v = kq4Var2.w;
                    nsb.w(jq4Var2, c02);
                    a7cVarArr[i2] = c02;
                }
                break;
        }
    }
}
