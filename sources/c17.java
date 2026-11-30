// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c17 implements r17, s17, xt2 {
    public final /* synthetic */ x17 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ c17(x17 x17Var, int i, int i2) {
        this.a = x17Var;
        this.b = i;
        this.c = i2;
    }

    @Override // xt2
    public final void accept(Object obj) {
        x17 x17Var = this.a;
        ((d07) x17Var.a.get()).getClass();
        v17 v17Var = x17Var.n;
        if (v17Var != null) {
            v17Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // s17
    public final void c(yj8 yj8Var, cz6 cz6Var, List list) {
        x17 x17Var = this.a;
        yj8Var.r0(list, x17Var.f(cz6Var, yj8Var, this.b), x17Var.f(cz6Var, yj8Var, this.c));
    }

    @Override // r17
    public final void e(yj8 yj8Var, cz6 cz6Var) {
        x17 x17Var = this.a;
        yj8Var.P(x17Var.f(cz6Var, yj8Var, this.b), x17Var.f(cz6Var, yj8Var, this.c));
    }
}
