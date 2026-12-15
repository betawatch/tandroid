// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a26 extends y16 {
    public final i26 e;
    public final b26 f;
    public final ij2 h;
    public final Object n;

    public a26(i26 i26Var, b26 b26Var, ij2 ij2Var, Object obj) {
        this.e = i26Var;
        this.f = b26Var;
        this.h = ij2Var;
        this.n = obj;
    }

    @Override // y16
    public final boolean k() {
        return false;
    }

    @Override // y16
    public final void l(Throwable th) {
        ij2 ij2Var = this.h;
        ij2 E = i26.E(ij2Var);
        i26 i26Var = this.e;
        b26 b26Var = this.f;
        Object obj = this.n;
        if (E == null || !i26Var.O(b26Var, E, obj)) {
            b26Var.a.c(new zd6(2), 2);
            ij2 E2 = i26.E(ij2Var);
            if (E2 == null || !i26Var.O(b26Var, E2, obj)) {
                i26Var.f(i26Var.p(b26Var, obj));
            }
        }
    }
}
