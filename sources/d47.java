// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class d47 implements s47, t47, sv2 {
    public final /* synthetic */ y47 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ d47(y47 y47Var, int i, int i2) {
        this.a = y47Var;
        this.b = i;
        this.c = i2;
    }

    @Override // sv2
    public final void accept(Object obj) {
        y47 y47Var = this.a;
        ((e37) y47Var.a.get()).getClass();
        w47 w47Var = y47Var.n;
        if (w47Var != null) {
            w47Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // t47
    public final void b(fo8 fo8Var, d27 d27Var, List list) {
        y47 y47Var = this.a;
        fo8Var.r0(list, y47Var.f(d27Var, fo8Var, this.b), y47Var.f(d27Var, fo8Var, this.c));
    }

    @Override // s47
    public final void f(fo8 fo8Var, d27 d27Var) {
        y47 y47Var = this.a;
        fo8Var.P(y47Var.f(d27Var, fo8Var, this.b), y47Var.f(d27Var, fo8Var, this.c));
    }
}
