// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lv6 extends ex6 {
    public final String a;
    public final kv6 b;

    public lv6(String str, kv6 kv6Var) {
        this.a = str;
        this.b = kv6Var;
    }

    @Override // ex6
    public final void f(int i) {
        kv6 kv6Var;
        String str = this.a;
        if (str == null || (kv6Var = this.b) == null) {
            return;
        }
        kv6Var.q(i, str);
    }

    @Override // ex6
    public final void i(int i) {
        kv6 kv6Var;
        String str = this.a;
        if (str == null || (kv6Var = this.b) == null) {
            return;
        }
        kv6Var.r(i, str);
    }
}
