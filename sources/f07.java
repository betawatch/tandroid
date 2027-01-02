// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class f07 implements u07, v07, ct2 {
    public final /* synthetic */ a17 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ f07(a17 a17Var, int i, int i2) {
        this.a = a17Var;
        this.b = i;
        this.c = i2;
    }

    @Override // v07
    public final void a(ej8 ej8Var, ey6 ey6Var, List list) {
        a17 a17Var = this.a;
        ej8Var.r0(list, a17Var.f(ey6Var, ej8Var, this.b), a17Var.f(ey6Var, ej8Var, this.c));
    }

    @Override // ct2
    public final void accept(Object obj) {
        a17 a17Var = this.a;
        ((gz6) a17Var.a.get()).getClass();
        y07 y07Var = a17Var.n;
        if (y07Var != null) {
            y07Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // u07
    public final void d(ej8 ej8Var, ey6 ey6Var) {
        a17 a17Var = this.a;
        ej8Var.P(a17Var.f(ey6Var, ej8Var, this.b), a17Var.f(ey6Var, ej8Var, this.c));
    }
}
