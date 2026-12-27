// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class cc7 implements oc7, pc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cc7(uc7 uc7Var, int i, byte b) {
        this.a = b;
        this.b = uc7Var;
        this.c = i;
    }

    @Override // pc7
    public final void a(kx8 kx8Var, z97 z97Var, List list) {
        byte b = this.a;
        int i = this.c;
        uc7 uc7Var = this.b;
        switch (b) {
            case 1:
                kx8Var.Z(uc7Var.f(z97Var, kx8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    kx8Var.r0(list, uc7Var.f(z97Var, kx8Var, i), uc7Var.f(z97Var, kx8Var, i + 1));
                    break;
                } else {
                    kx8Var.A0(uc7Var.f(z97Var, kx8Var, i), (l67) list.get(0));
                    break;
                }
            default:
                kx8Var.Z(uc7Var.f(z97Var, kx8Var, i), list);
                break;
        }
    }

    @Override // oc7
    public final void g(kx8 kx8Var, z97 z97Var) {
        byte b = this.a;
        int i = this.c;
        uc7 uc7Var = this.b;
        switch (b) {
            case 0:
                kx8Var.W(uc7Var.f(z97Var, kx8Var, i));
                break;
            default:
                kx8Var.O(uc7Var.f(z97Var, kx8Var, i));
                break;
        }
    }
}
