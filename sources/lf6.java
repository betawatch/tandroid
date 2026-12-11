// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lf6 extends mf6 implements w86 {
    public final z86 e;
    public final /* synthetic */ dp7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf6(dp7 dp7Var, z86 z86Var, iy7 iy7Var) {
        super(dp7Var, iy7Var);
        this.f = dp7Var;
        this.e = z86Var;
    }

    @Override // w86
    public final void b(z86 z86Var, p86 p86Var) {
        z86 z86Var2 = this.e;
        q86 q86Var = z86Var2.m().b;
        if (q86Var == q86.a) {
            this.f.h(this.a);
            return;
        }
        q86 q86Var2 = null;
        while (q86Var2 != q86Var) {
            a(e());
            q86Var2 = q86Var;
            q86Var = z86Var2.m().b;
        }
    }

    @Override // mf6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // mf6
    public final boolean d(z86 z86Var) {
        return this.e == z86Var;
    }

    @Override // mf6
    public final boolean e() {
        return this.e.m().b.compareTo(q86.d) >= 0;
    }
}
