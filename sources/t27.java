// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class t27 implements i37, j37, kv2 {
    public final /* synthetic */ o37 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ t27(o37 o37Var, int i, int i2) {
        this.a = o37Var;
        this.b = i;
        this.c = i2;
    }

    @Override // kv2
    public final void accept(Object obj) {
        o37 o37Var = this.a;
        ((u17) o37Var.a.get()).getClass();
        m37 m37Var = o37Var.n;
        if (m37Var != null) {
            m37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // j37
    public final void c(tl8 tl8Var, t07 t07Var, List list) {
        o37 o37Var = this.a;
        tl8Var.r0(list, o37Var.f(t07Var, tl8Var, this.b), o37Var.f(t07Var, tl8Var, this.c));
    }

    @Override // i37
    public final void e(tl8 tl8Var, t07 t07Var) {
        o37 o37Var = this.a;
        tl8Var.P(o37Var.f(t07Var, tl8Var, this.b), o37Var.f(t07Var, tl8Var, this.c));
    }
}
