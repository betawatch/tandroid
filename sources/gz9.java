// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gz9 {
    public final /* synthetic */ byte a;
    public final List b;
    public final p8f[] c;
    public final jv4 d;

    public gz9(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new p8f[list.size()];
                jv4 jv4Var = new jv4(new d4b(this, (byte) 23));
                this.d = jv4Var;
                jv4Var.o(3);
                break;
            default:
                this.b = list;
                this.c = new p8f[list.size()];
                this.d = new jv4(new mr9(this, (byte) 4));
                break;
        }
    }

    public final void a(long j, r18 r18Var) {
        if (r18Var.a() >= 9) {
            int m = r18Var.m();
            int m2 = r18Var.m();
            int A = r18Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, r18Var);
            }
        }
    }

    public final void b(g84 g84Var, ldf ldfVar) {
        byte b = this.a;
        List list = this.b;
        p8f[] p8fVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < p8fVarArr.length; i++) {
                    ldfVar.a();
                    ldfVar.b();
                    p8f D1 = g84Var.D1(ldfVar.d, 3);
                    wo4 wo4Var = (wo4) list.get(i);
                    String str = wo4Var.t;
                    d7i.h("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = wo4Var.a;
                    if (str2 == null) {
                        ldfVar.b();
                        str2 = ldfVar.e;
                    }
                    vo4 vo4Var = new vo4();
                    vo4Var.a = str2;
                    vo4Var.r = ch7.n("video/mp2t");
                    vo4Var.s = ch7.n(str);
                    vo4Var.e = wo4Var.e;
                    vo4Var.d = wo4Var.d;
                    vo4Var.S = wo4Var.T;
                    vo4Var.v = wo4Var.w;
                    dja.s(vo4Var, D1);
                    p8fVarArr[i] = D1;
                }
                break;
            default:
                for (int i2 = 0; i2 < p8fVarArr.length; i2++) {
                    ldfVar.a();
                    ldfVar.b();
                    p8f D12 = g84Var.D1(ldfVar.d, 3);
                    wo4 wo4Var2 = (wo4) list.get(i2);
                    String str3 = wo4Var2.t;
                    d7i.h("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    vo4 vo4Var2 = new vo4();
                    ldfVar.b();
                    vo4Var2.a = ldfVar.e;
                    vo4Var2.r = ch7.n("video/mp2t");
                    vo4Var2.s = ch7.n(str3);
                    vo4Var2.e = wo4Var2.e;
                    vo4Var2.d = wo4Var2.d;
                    vo4Var2.S = wo4Var2.T;
                    vo4Var2.v = wo4Var2.w;
                    dja.s(vo4Var2, D12);
                    p8fVarArr[i2] = D12;
                }
                break;
        }
    }
}
