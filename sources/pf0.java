// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pf0 implements pd1 {
    public final of0[] a;

    public pf0(of0[] of0VarArr) {
        this.a = of0VarArr;
    }

    @Override // pd1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (of0 of0Var : this.a) {
            uv3 uv3Var = of0Var.f;
            if (uv3Var == null) {
                i46.f("handle");
                throw null;
            }
            uv3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
