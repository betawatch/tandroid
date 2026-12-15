// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class e57 implements q57, r57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w57 b;
    public final /* synthetic */ int c;

    public /* synthetic */ e57(w57 w57Var, int i, byte b) {
        this.a = b;
        this.b = w57Var;
        this.c = i;
    }

    @Override // r57
    public final void b(ip8 ip8Var, a37 a37Var, List list) {
        byte b = this.a;
        int i = this.c;
        w57 w57Var = this.b;
        switch (b) {
            case 1:
                ip8Var.Z(w57Var.f(a37Var, ip8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    ip8Var.r0(list, w57Var.f(a37Var, ip8Var, i), w57Var.f(a37Var, ip8Var, i + 1));
                    break;
                } else {
                    ip8Var.A0(w57Var.f(a37Var, ip8Var, i), (kz6) list.get(0));
                    break;
                }
            default:
                ip8Var.Z(w57Var.f(a37Var, ip8Var, i), list);
                break;
        }
    }

    @Override // q57
    public final void f(ip8 ip8Var, a37 a37Var) {
        byte b = this.a;
        int i = this.c;
        w57 w57Var = this.b;
        switch (b) {
            case 0:
                ip8Var.W(w57Var.f(a37Var, ip8Var, i));
                break;
            default:
                ip8Var.O(w57Var.f(a37Var, ip8Var, i));
                break;
        }
    }
}
