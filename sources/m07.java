// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class m07 extends e27 {
    public final String a;
    public final l07 b;

    public m07(String str, l07 l07Var) {
        this.a = str;
        this.b = l07Var;
    }

    @Override // e27
    public final void f(int i) {
        l07 l07Var;
        String str = this.a;
        if (str == null || (l07Var = this.b) == null) {
            return;
        }
        l07Var.q(i, str);
    }

    @Override // e27
    public final void i(int i) {
        l07 l07Var;
        String str = this.a;
        if (str == null || (l07Var = this.b) == null) {
            return;
        }
        l07Var.r(i, str);
    }
}
