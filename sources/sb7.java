// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class sb7 implements hc7, ic7, ly2 {
    public final /* synthetic */ nc7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ sb7(nc7 nc7Var, int i, int i2) {
        this.a = nc7Var;
        this.b = i;
        this.c = i2;
    }

    @Override // ic7
    public final void a(pw8 pw8Var, s97 s97Var, List list) {
        nc7 nc7Var = this.a;
        pw8Var.r0(list, nc7Var.f(s97Var, pw8Var, this.b), nc7Var.f(s97Var, pw8Var, this.c));
    }

    @Override // ly2
    public final void accept(Object obj) {
        nc7 nc7Var = this.a;
        ((ta7) nc7Var.a.get()).getClass();
        lc7 lc7Var = nc7Var.n;
        if (lc7Var != null) {
            lc7Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // hc7
    public final void f(pw8 pw8Var, s97 s97Var) {
        nc7 nc7Var = this.a;
        pw8Var.P(nc7Var.f(s97Var, pw8Var, this.b), nc7Var.f(s97Var, pw8Var, this.c));
    }
}
