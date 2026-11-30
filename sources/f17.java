// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f17 implements r17, s17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x17 b;
    public final /* synthetic */ int c;

    public /* synthetic */ f17(x17 x17Var, int i, byte b) {
        this.a = b;
        this.b = x17Var;
        this.c = i;
    }

    @Override // s17
    public final void c(yj8 yj8Var, cz6 cz6Var, List list) {
        byte b = this.a;
        int i = this.c;
        x17 x17Var = this.b;
        switch (b) {
            case 1:
                yj8Var.Z(x17Var.f(cz6Var, yj8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    yj8Var.r0(list, x17Var.f(cz6Var, yj8Var, i), x17Var.f(cz6Var, yj8Var, i + 1));
                    break;
                } else {
                    yj8Var.A0(x17Var.f(cz6Var, yj8Var, i), (lv6) list.get(0));
                    break;
                }
            default:
                yj8Var.Z(x17Var.f(cz6Var, yj8Var, i), list);
                break;
        }
    }

    @Override // r17
    public final void e(yj8 yj8Var, cz6 cz6Var) {
        byte b = this.a;
        int i = this.c;
        x17 x17Var = this.b;
        switch (b) {
            case 0:
                yj8Var.W(x17Var.f(cz6Var, yj8Var, i));
                break;
            default:
                yj8Var.O(x17Var.f(cz6Var, yj8Var, i));
                break;
        }
    }
}
