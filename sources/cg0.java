// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cg0 extends gr5 {
    public final /* synthetic */ byte e;

    @Override // gr5
    public final wk6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                gn6 gn6Var = this.a;
                gn6Var.g = i;
                if (gn6Var.d() != '[') {
                    return null;
                }
                this.d++;
                ure e = e("![");
                gn6 gn6Var2 = this.a;
                c01 c01Var = gn6Var2.i;
                c01 c01Var2 = new c01(e, i, c01Var, gn6Var2.h, true);
                if (c01Var != null) {
                    c01Var.c = true;
                }
                gn6Var2.i = c01Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                ure e2 = e("[");
                gn6 gn6Var3 = this.a;
                c01 c01Var3 = gn6Var3.i;
                c01 c01Var4 = new c01(e2, i2, c01Var3, gn6Var3.h, false);
                if (c01Var3 != null) {
                    c01Var3.c = true;
                }
                gn6Var3.i = c01Var4;
                return e2;
        }
    }

    @Override // gr5
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
