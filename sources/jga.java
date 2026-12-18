// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jga {
    public final /* synthetic */ byte a;
    public final List b;
    public final rkc[] c;
    public final u25 d;

    public jga(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new rkc[list.size()];
                u25 u25Var = new u25(new t6c((Object) this, (byte) 13));
                this.d = u25Var;
                u25Var.o(3);
                break;
            default:
                this.b = list;
                this.c = new rkc[list.size()];
                this.d = new u25(new dp9((Object) this, (byte) 26));
                break;
        }
    }

    public final void a(long j, jd8 jd8Var) {
        if (jd8Var.a() >= 9) {
            int m = jd8Var.m();
            int m2 = jd8Var.m();
            int A = jd8Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, jd8Var);
            }
        }
    }

    public final void b(re4 re4Var, mpc mpcVar) {
        byte b = this.a;
        List list = this.b;
        rkc[] rkcVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < rkcVarArr.length; i++) {
                    mpcVar.a();
                    mpcVar.b();
                    rkc I1 = re4Var.I1(mpcVar.d, 3);
                    ew4 ew4Var = (ew4) list.get(i);
                    String str = ew4Var.t;
                    nif.h("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = ew4Var.a;
                    if (str2 == null) {
                        mpcVar.b();
                        str2 = mpcVar.e;
                    }
                    dw4 dw4Var = new dw4();
                    dw4Var.a = str2;
                    dw4Var.r = ns7.n("video/mp2t");
                    dw4Var.s = ns7.n(str);
                    dw4Var.e = ew4Var.e;
                    dw4Var.d = ew4Var.d;
                    dw4Var.S = ew4Var.T;
                    dw4Var.v = ew4Var.w;
                    cyb.t(dw4Var, I1);
                    rkcVarArr[i] = I1;
                }
                break;
            default:
                for (int i2 = 0; i2 < rkcVarArr.length; i2++) {
                    mpcVar.a();
                    mpcVar.b();
                    rkc I12 = re4Var.I1(mpcVar.d, 3);
                    ew4 ew4Var2 = (ew4) list.get(i2);
                    String str3 = ew4Var2.t;
                    nif.h("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    dw4 dw4Var2 = new dw4();
                    mpcVar.b();
                    dw4Var2.a = mpcVar.e;
                    dw4Var2.r = ns7.n("video/mp2t");
                    dw4Var2.s = ns7.n(str3);
                    dw4Var2.e = ew4Var2.e;
                    dw4Var2.d = ew4Var2.d;
                    dw4Var2.S = ew4Var2.T;
                    dw4Var2.v = ew4Var2.w;
                    cyb.t(dw4Var2, I12);
                    rkcVarArr[i2] = I12;
                }
                break;
        }
    }
}
