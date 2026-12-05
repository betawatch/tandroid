// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class h6a {
    public final /* synthetic */ byte a;
    public final List b;
    public final j9c[] c;
    public final sx4 d;

    public h6a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new j9c[list.size()];
                sx4 sx4Var = new sx4(new t0c(this, (byte) 6));
                this.d = sx4Var;
                sx4Var.o(3);
                break;
            default:
                this.b = list;
                this.c = new j9c[list.size()];
                this.d = new sx4(new pl9(this, (byte) 23));
                break;
        }
    }

    public final void a(long j, l48 l48Var) {
        if (l48Var.a() >= 9) {
            int m = l48Var.m();
            int m2 = l48Var.m();
            int A = l48Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, l48Var);
            }
        }
    }

    public final void b(ga4 ga4Var, ydc ydcVar) {
        byte b = this.a;
        List list = this.b;
        j9c[] j9cVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < j9cVarArr.length; i++) {
                    ydcVar.a();
                    ydcVar.b();
                    j9c e0 = ga4Var.e0(ydcVar.d, 3);
                    mr4 mr4Var = (mr4) list.get(i);
                    String str = mr4Var.t;
                    q4f.h("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = mr4Var.a;
                    if (str2 == null) {
                        ydcVar.b();
                        str2 = ydcVar.e;
                    }
                    lr4 lr4Var = new lr4();
                    lr4Var.a = str2;
                    lr4Var.r = uk7.n("video/mp2t");
                    lr4Var.s = uk7.n(str);
                    lr4Var.e = mr4Var.e;
                    lr4Var.d = mr4Var.d;
                    lr4Var.S = mr4Var.T;
                    lr4Var.v = mr4Var.w;
                    wub.w(lr4Var, e0);
                    j9cVarArr[i] = e0;
                }
                break;
            default:
                for (int i2 = 0; i2 < j9cVarArr.length; i2++) {
                    ydcVar.a();
                    ydcVar.b();
                    j9c e02 = ga4Var.e0(ydcVar.d, 3);
                    mr4 mr4Var2 = (mr4) list.get(i2);
                    String str3 = mr4Var2.t;
                    q4f.h("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    lr4 lr4Var2 = new lr4();
                    ydcVar.b();
                    lr4Var2.a = ydcVar.e;
                    lr4Var2.r = uk7.n("video/mp2t");
                    lr4Var2.s = uk7.n(str3);
                    lr4Var2.e = mr4Var2.e;
                    lr4Var2.d = mr4Var2.d;
                    lr4Var2.S = mr4Var2.T;
                    lr4Var2.v = mr4Var2.w;
                    wub.w(lr4Var2, e02);
                    j9cVarArr[i2] = e02;
                }
                break;
        }
    }
}
