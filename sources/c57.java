// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c57 implements r57, s57, ew2 {
    public final /* synthetic */ x57 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ c57(x57 x57Var, int i, int i2) {
        this.a = x57Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ew2
    public final void accept(Object obj) {
        x57 x57Var = this.a;
        ((e47) x57Var.a.get()).getClass();
        v57 v57Var = x57Var.n;
        if (v57Var != null) {
            v57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // s57
    public final void b(jp8 jp8Var, b37 b37Var, List list) {
        x57 x57Var = this.a;
        jp8Var.r0(list, x57Var.f(b37Var, jp8Var, this.b), x57Var.f(b37Var, jp8Var, this.c));
    }

    @Override // r57
    public final void f(jp8 jp8Var, b37 b37Var) {
        x57 x57Var = this.a;
        jp8Var.P(x57Var.f(b37Var, jp8Var, this.b), x57Var.f(b37Var, jp8Var, this.c));
    }
}
