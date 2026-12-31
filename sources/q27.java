// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class q27 implements c37, d37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i37 b;
    public final /* synthetic */ int c;

    public /* synthetic */ q27(i37 i37Var, int i, byte b) {
        this.a = b;
        this.b = i37Var;
        this.c = i;
    }

    @Override // d37
    public final void a(yl8 yl8Var, l07 l07Var, List list) {
        byte b = this.a;
        int i = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 1:
                yl8Var.Z(i37Var.f(l07Var, yl8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    yl8Var.r0(list, i37Var.f(l07Var, yl8Var, i), i37Var.f(l07Var, yl8Var, i + 1));
                    break;
                } else {
                    yl8Var.A0(i37Var.f(l07Var, yl8Var, i), (ww6) list.get(0));
                    break;
                }
            default:
                yl8Var.Z(i37Var.f(l07Var, yl8Var, i), list);
                break;
        }
    }

    @Override // c37
    public final void g(yl8 yl8Var, l07 l07Var) {
        byte b = this.a;
        int i = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                yl8Var.W(i37Var.f(l07Var, yl8Var, i));
                break;
            default:
                yl8Var.O(i37Var.f(l07Var, yl8Var, i));
                break;
        }
    }
}
