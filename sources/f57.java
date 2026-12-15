// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
    public final void b(jp8 jp8Var, b37 b37Var, List list) {
        byte b = this.a;
        int i = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 1:
                jp8Var.Z(x57Var.f(b37Var, jp8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    jp8Var.r0(list, x57Var.f(b37Var, jp8Var, i), x57Var.f(b37Var, jp8Var, i + 1));
                    break;
                } else {
                    jp8Var.A0(x57Var.f(b37Var, jp8Var, i), (lz6) list.get(0));
                    break;
                }
            default:
                jp8Var.Z(x57Var.f(b37Var, jp8Var, i), list);
                break;
        }
    }

    @Override // r57
    public final void f(jp8 jp8Var, b37 b37Var) {
        byte b = this.a;
        int i = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                jp8Var.W(x57Var.f(b37Var, jp8Var, i));
                break;
            default:
                jp8Var.O(x57Var.f(b37Var, jp8Var, i));
                break;
        }
    }
}
