// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class h57 implements t57, u57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z57 b;
    public final /* synthetic */ int c;

    public /* synthetic */ h57(z57 z57Var, int i, byte b) {
        this.a = b;
        this.b = z57Var;
        this.c = i;
    }

    @Override // u57
    public final void b(lp8 lp8Var, d37 d37Var, List list) {
        byte b = this.a;
        int i = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 1:
                lp8Var.Z(z57Var.f(d37Var, lp8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    lp8Var.r0(list, z57Var.f(d37Var, lp8Var, i), z57Var.f(d37Var, lp8Var, i + 1));
                    break;
                } else {
                    lp8Var.A0(z57Var.f(d37Var, lp8Var, i), (nz6) list.get(0));
                    break;
                }
            default:
                lp8Var.Z(z57Var.f(d37Var, lp8Var, i), list);
                break;
        }
    }

    @Override // t57
    public final void f(lp8 lp8Var, d37 d37Var) {
        byte b = this.a;
        int i = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                lp8Var.W(z57Var.f(d37Var, lp8Var, i));
                break;
            default:
                lp8Var.O(z57Var.f(d37Var, lp8Var, i));
                break;
        }
    }
}
