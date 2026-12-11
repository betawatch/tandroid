// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class g47 implements s47, t47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y47 b;
    public final /* synthetic */ int c;

    public /* synthetic */ g47(y47 y47Var, int i, byte b) {
        this.a = b;
        this.b = y47Var;
        this.c = i;
    }

    @Override // t47
    public final void b(fo8 fo8Var, d27 d27Var, List list) {
        byte b = this.a;
        int i = this.c;
        y47 y47Var = this.b;
        switch (b) {
            case 1:
                fo8Var.Z(y47Var.f(d27Var, fo8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    fo8Var.r0(list, y47Var.f(d27Var, fo8Var, i), y47Var.f(d27Var, fo8Var, i + 1));
                    break;
                } else {
                    fo8Var.A0(y47Var.f(d27Var, fo8Var, i), (my6) list.get(0));
                    break;
                }
            default:
                fo8Var.Z(y47Var.f(d27Var, fo8Var, i), list);
                break;
        }
    }

    @Override // s47
    public final void f(fo8 fo8Var, d27 d27Var) {
        byte b = this.a;
        int i = this.c;
        y47 y47Var = this.b;
        switch (b) {
            case 0:
                fo8Var.W(y47Var.f(d27Var, fo8Var, i));
                break;
            default:
                fo8Var.O(y47Var.f(d27Var, fo8Var, i));
                break;
        }
    }
}
