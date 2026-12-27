// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pf0 implements od1 {
    public final of0[] a;

    public pf0(of0[] of0VarArr) {
        this.a = of0VarArr;
    }

    @Override // od1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (of0 of0Var : this.a) {
            tv3 tv3Var = of0Var.f;
            if (tv3Var == null) {
                g46.f("handle");
                throw null;
            }
            tv3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
