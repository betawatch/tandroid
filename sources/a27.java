// default package

import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class a27 implements p27, q27, ru2 {
    public final /* synthetic */ v27 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ a27(v27 v27Var, int i, int i2) {
        this.a = v27Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ru2
    public final void accept(Object obj) {
        v27 v27Var = this.a;
        ((b17) v27Var.a.get()).getClass();
        t27 t27Var = v27Var.n;
        if (t27Var != null) {
            t27Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // q27
    public final void c(el8 el8Var, a07 a07Var, List list) {
        v27 v27Var = this.a;
        el8Var.r0(list, v27Var.f(a07Var, el8Var, this.b), v27Var.f(a07Var, el8Var, this.c));
    }

    @Override // p27
    public final void e(el8 el8Var, a07 a07Var) {
        v27 v27Var = this.a;
        el8Var.P(v27Var.f(a07Var, el8Var, this.b), v27Var.f(a07Var, el8Var, this.c));
    }
}
