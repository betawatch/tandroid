// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class n27 implements c37, d37, zt2 {
    public final /* synthetic */ i37 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ n27(i37 i37Var, int i, int i2) {
        this.a = i37Var;
        this.b = i;
        this.c = i2;
    }

    @Override // d37
    public final void a(yl8 yl8Var, l07 l07Var, List list) {
        i37 i37Var = this.a;
        yl8Var.r0(list, i37Var.f(l07Var, yl8Var, this.b), i37Var.f(l07Var, yl8Var, this.c));
    }

    @Override // zt2
    public final void accept(Object obj) {
        i37 i37Var = this.a;
        ((n17) i37Var.a.get()).getClass();
        g37 g37Var = i37Var.n;
        if (g37Var != null) {
            g37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // c37
    public final void g(yl8 yl8Var, l07 l07Var) {
        i37 i37Var = this.a;
        yl8Var.P(i37Var.f(l07Var, yl8Var, this.b), i37Var.f(l07Var, yl8Var, this.c));
    }
}
