// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class o37 implements a47, b47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g47 b;
    public final /* synthetic */ int c;

    public /* synthetic */ o37(g47 g47Var, int i, byte b) {
        this.a = b;
        this.b = g47Var;
        this.c = i;
    }

    @Override // a47
    public final void c(in8 in8Var, l17 l17Var) {
        byte b = this.a;
        int i = this.c;
        g47 g47Var = this.b;
        switch (b) {
            case 0:
                in8Var.W(g47Var.f(l17Var, in8Var, i));
                break;
            default:
                in8Var.O(g47Var.f(l17Var, in8Var, i));
                break;
        }
    }

    @Override // b47
    public final void d(in8 in8Var, l17 l17Var, List list) {
        byte b = this.a;
        int i = this.c;
        g47 g47Var = this.b;
        switch (b) {
            case 1:
                in8Var.Z(g47Var.f(l17Var, in8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    in8Var.r0(list, g47Var.f(l17Var, in8Var, i), g47Var.f(l17Var, in8Var, i + 1));
                    break;
                } else {
                    in8Var.A0(g47Var.f(l17Var, in8Var, i), (tx6) list.get(0));
                    break;
                }
            default:
                in8Var.Z(g47Var.f(l17Var, in8Var, i), list);
                break;
        }
    }
}
