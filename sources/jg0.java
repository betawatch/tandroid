// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jg0 extends ow5 {
    public final /* synthetic */ byte e;

    @Override // ow5
    public final rq6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                ht6 ht6Var = this.a;
                ht6Var.g = i;
                if (ht6Var.d() != '[') {
                    return null;
                }
                this.d++;
                nie e = e("![");
                ht6 ht6Var2 = this.a;
                s01 s01Var = ht6Var2.i;
                s01 s01Var2 = new s01(e, i, s01Var, ht6Var2.h, true);
                if (s01Var != null) {
                    s01Var.d = true;
                }
                ht6Var2.i = s01Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                nie e2 = e("[");
                ht6 ht6Var3 = this.a;
                s01 s01Var3 = ht6Var3.i;
                s01 s01Var4 = new s01(e2, i2, s01Var3, ht6Var3.h, false);
                if (s01Var3 != null) {
                    s01Var3.d = true;
                }
                ht6Var3.i = s01Var4;
                return e2;
        }
    }

    @Override // ow5
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
