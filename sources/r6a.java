// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r6a {
    public final /* synthetic */ byte a;
    public final List b;
    public final p9c[] c;
    public final yx4 d;

    public r6a(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new p9c[list.size()];
                yx4 yx4Var = new yx4(new a1c(this, (byte) 6));
                this.d = yx4Var;
                yx4Var.o(3);
                break;
            default:
                this.b = list;
                this.c = new p9c[list.size()];
                this.d = new yx4(new am9(this, (byte) 23));
                break;
        }
    }

    public final void a(long j, r48 r48Var) {
        if (r48Var.a() >= 9) {
            int m = r48Var.m();
            int m2 = r48Var.m();
            int A = r48Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, r48Var);
            }
        }
    }

    public final void b(ka4 ka4Var, eec eecVar) {
        byte b = this.a;
        List list = this.b;
        p9c[] p9cVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < p9cVarArr.length; i++) {
                    eecVar.a();
                    eecVar.b();
                    p9c a0 = ka4Var.a0(eecVar.d, 3);
                    or4 or4Var = (or4) list.get(i);
                    String str = or4Var.t;
                    u4f.h("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = or4Var.a;
                    if (str2 == null) {
                        eecVar.b();
                        str2 = eecVar.e;
                    }
                    nr4 nr4Var = new nr4();
                    nr4Var.a = str2;
                    nr4Var.r = al7.n("video/mp2t");
                    nr4Var.s = al7.n(str);
                    nr4Var.e = or4Var.e;
                    nr4Var.d = or4Var.d;
                    nr4Var.S = or4Var.T;
                    nr4Var.v = or4Var.w;
                    pvb.v(nr4Var, a0);
                    p9cVarArr[i] = a0;
                }
                break;
            default:
                for (int i2 = 0; i2 < p9cVarArr.length; i2++) {
                    eecVar.a();
                    eecVar.b();
                    p9c a02 = ka4Var.a0(eecVar.d, 3);
                    or4 or4Var2 = (or4) list.get(i2);
                    String str3 = or4Var2.t;
                    u4f.h("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    nr4 nr4Var2 = new nr4();
                    eecVar.b();
                    nr4Var2.a = eecVar.e;
                    nr4Var2.r = al7.n("video/mp2t");
                    nr4Var2.s = al7.n(str3);
                    nr4Var2.e = or4Var2.e;
                    nr4Var2.d = or4Var2.d;
                    nr4Var2.S = or4Var2.T;
                    nr4Var2.v = or4Var2.w;
                    pvb.v(nr4Var2, a02);
                    p9cVarArr[i2] = a02;
                }
                break;
        }
    }
}
