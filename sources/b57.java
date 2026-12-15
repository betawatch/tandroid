// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class b57 implements n57, o57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t57 b;
    public final /* synthetic */ int c;

    public /* synthetic */ b57(t57 t57Var, int i, byte b) {
        this.a = b;
        this.b = t57Var;
        this.c = i;
    }

    @Override // o57
    public final void b(fp8 fp8Var, x27 x27Var, List list) {
        byte b = this.a;
        int i = this.c;
        t57 t57Var = this.b;
        switch (b) {
            case 1:
                fp8Var.Z(t57Var.f(x27Var, fp8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    fp8Var.r0(list, t57Var.f(x27Var, fp8Var, i), t57Var.f(x27Var, fp8Var, i + 1));
                    break;
                } else {
                    fp8Var.A0(t57Var.f(x27Var, fp8Var, i), (hz6) list.get(0));
                    break;
                }
            default:
                fp8Var.Z(t57Var.f(x27Var, fp8Var, i), list);
                break;
        }
    }

    @Override // n57
    public final void f(fp8 fp8Var, x27 x27Var) {
        byte b = this.a;
        int i = this.c;
        t57 t57Var = this.b;
        switch (b) {
            case 0:
                fp8Var.W(t57Var.f(x27Var, fp8Var, i));
                break;
            default:
                fp8Var.O(t57Var.f(x27Var, fp8Var, i));
                break;
        }
    }
}
