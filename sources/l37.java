// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class l37 implements a47, b47, ov2 {
    public final /* synthetic */ g47 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ l37(g47 g47Var, int i, int i2) {
        this.a = g47Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ov2
    public final void accept(Object obj) {
        g47 g47Var = this.a;
        ((m27) g47Var.a.get()).getClass();
        e47 e47Var = g47Var.n;
        if (e47Var != null) {
            e47Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // a47
    public final void c(in8 in8Var, l17 l17Var) {
        g47 g47Var = this.a;
        in8Var.P(g47Var.f(l17Var, in8Var, this.b), g47Var.f(l17Var, in8Var, this.c));
    }

    @Override // b47
    public final void d(in8 in8Var, l17 l17Var, List list) {
        g47 g47Var = this.a;
        in8Var.r0(list, g47Var.f(l17Var, in8Var, this.b), g47Var.f(l17Var, in8Var, this.c));
    }
}
