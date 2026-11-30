// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class b07 implements q07, r07, xt2 {
    public final /* synthetic */ w07 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ b07(w07 w07Var, int i, int i2) {
        this.a = w07Var;
        this.b = i;
        this.c = i2;
    }

    @Override // xt2
    public final void accept(Object obj) {
        w07 w07Var = this.a;
        ((cz6) w07Var.a.get()).getClass();
        u07 u07Var = w07Var.n;
        if (u07Var != null) {
            u07Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // r07
    public final void b(qi8 qi8Var, by6 by6Var, List list) {
        w07 w07Var = this.a;
        qi8Var.r0(list, w07Var.f(by6Var, qi8Var, this.b), w07Var.f(by6Var, qi8Var, this.c));
    }

    @Override // q07
    public final void d(qi8 qi8Var, by6 by6Var) {
        w07 w07Var = this.a;
        qi8Var.P(w07Var.f(by6Var, qi8Var, this.b), w07Var.f(by6Var, qi8Var, this.c));
    }
}
