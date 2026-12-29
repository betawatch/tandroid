// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v17 extends m37 {
    public final String a;
    public final u17 b;

    public v17(String str, u17 u17Var) {
        this.a = str;
        this.b = u17Var;
    }

    @Override // m37
    public final void f(int i) {
        u17 u17Var;
        String str = this.a;
        if (str == null || (u17Var = this.b) == null) {
            return;
        }
        u17Var.q(i, str);
    }

    @Override // m37
    public final void i(int i) {
        u17 u17Var;
        String str = this.a;
        if (str == null || (u17Var = this.b) == null) {
            return;
        }
        u17Var.r(i, str);
    }
}
