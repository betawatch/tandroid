// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ob7 implements ac7, bc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ob7(gc7 gc7Var, int i, byte b) {
        this.a = b;
        this.b = gc7Var;
        this.c = i;
    }

    @Override // bc7
    public final void a(kw8 kw8Var, l97 l97Var, List list) {
        byte b = this.a;
        int i = this.c;
        gc7 gc7Var = this.b;
        switch (b) {
            case 1:
                kw8Var.Z(gc7Var.f(l97Var, kw8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    kw8Var.r0(list, gc7Var.f(l97Var, kw8Var, i), gc7Var.f(l97Var, kw8Var, i + 1));
                    break;
                } else {
                    kw8Var.A0(gc7Var.f(l97Var, kw8Var, i), (x57) list.get(0));
                    break;
                }
            default:
                kw8Var.Z(gc7Var.f(l97Var, kw8Var, i), list);
                break;
        }
    }

    @Override // ac7
    public final void f(kw8 kw8Var, l97 l97Var) {
        byte b = this.a;
        int i = this.c;
        gc7 gc7Var = this.b;
        switch (b) {
            case 0:
                kw8Var.W(gc7Var.f(l97Var, kw8Var, i));
                break;
            default:
                kw8Var.O(gc7Var.f(l97Var, kw8Var, i));
                break;
        }
    }
}
