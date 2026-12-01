// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class e27 implements q27, r27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w27 b;
    public final /* synthetic */ int c;

    public /* synthetic */ e27(w27 w27Var, int i, byte b) {
        this.a = b;
        this.b = w27Var;
        this.c = i;
    }

    @Override // r27
    public final void b(cl8 cl8Var, b07 b07Var, List list) {
        byte b = this.a;
        int i = this.c;
        w27 w27Var = this.b;
        switch (b) {
            case 1:
                cl8Var.Z(w27Var.f(b07Var, cl8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    cl8Var.r0(list, w27Var.f(b07Var, cl8Var, i), w27Var.f(b07Var, cl8Var, i + 1));
                    break;
                } else {
                    cl8Var.A0(w27Var.f(b07Var, cl8Var, i), (jw6) list.get(0));
                    break;
                }
            default:
                cl8Var.Z(w27Var.f(b07Var, cl8Var, i), list);
                break;
        }
    }

    @Override // q27
    public final void f(cl8 cl8Var, b07 b07Var) {
        byte b = this.a;
        int i = this.c;
        w27 w27Var = this.b;
        switch (b) {
            case 0:
                cl8Var.W(w27Var.f(b07Var, cl8Var, i));
                break;
            default:
                cl8Var.O(w27Var.f(b07Var, cl8Var, i));
                break;
        }
    }
}
