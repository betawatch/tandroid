// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class b57 implements q57, r57, ew2 {
    public final /* synthetic */ w57 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ b57(w57 w57Var, int i, int i2) {
        this.a = w57Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ew2
    public final void accept(Object obj) {
        w57 w57Var = this.a;
        ((d47) w57Var.a.get()).getClass();
        u57 u57Var = w57Var.n;
        if (u57Var != null) {
            u57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // r57
    public final void b(ip8 ip8Var, a37 a37Var, List list) {
        w57 w57Var = this.a;
        ip8Var.r0(list, w57Var.f(a37Var, ip8Var, this.b), w57Var.f(a37Var, ip8Var, this.c));
    }

    @Override // q57
    public final void f(ip8 ip8Var, a37 a37Var) {
        w57 w57Var = this.a;
        ip8Var.P(w57Var.f(a37Var, ip8Var, this.b), w57Var.f(a37Var, ip8Var, this.c));
    }
}
