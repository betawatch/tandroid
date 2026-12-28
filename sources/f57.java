// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class f57 implements r57, s57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x57 b;
    public final /* synthetic */ int c;

    public /* synthetic */ f57(x57 x57Var, int i, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = i;
    }

    @Override // s57
    public final void a(ap8 ap8Var, c37 c37Var, List list) {
        byte b = this.a;
        int i = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 1:
                ap8Var.Z(x57Var.f(c37Var, ap8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    ap8Var.r0(list, x57Var.f(c37Var, ap8Var, i), x57Var.f(c37Var, ap8Var, i + 1));
                    break;
                } else {
                    ap8Var.A0(x57Var.f(c37Var, ap8Var, i), (nz6) list.get(0));
                    break;
                }
            default:
                ap8Var.Z(x57Var.f(c37Var, ap8Var, i), list);
                break;
        }
    }

    @Override // r57
    public final void d(ap8 ap8Var, c37 c37Var) {
        byte b = this.a;
        int i = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                ap8Var.W(x57Var.f(c37Var, ap8Var, i));
                break;
            default:
                ap8Var.O(x57Var.f(c37Var, ap8Var, i));
                break;
        }
    }
}
