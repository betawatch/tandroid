// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class e57 implements t57, u57, ew2 {
    public final /* synthetic */ z57 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ e57(z57 z57Var, int i, int i2) {
        this.a = z57Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ew2
    public final void accept(Object obj) {
        z57 z57Var = this.a;
        ((g47) z57Var.a.get()).getClass();
        x57 x57Var = z57Var.n;
        if (x57Var != null) {
            x57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // u57
    public final void b(lp8 lp8Var, d37 d37Var, List list) {
        z57 z57Var = this.a;
        lp8Var.r0(list, z57Var.f(d37Var, lp8Var, this.b), z57Var.f(d37Var, lp8Var, this.c));
    }

    @Override // t57
    public final void f(lp8 lp8Var, d37 d37Var) {
        z57 z57Var = this.a;
        lp8Var.P(z57Var.f(d37Var, lp8Var, this.b), z57Var.f(d37Var, lp8Var, this.c));
    }
}
