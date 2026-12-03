// default package

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class v27 implements k37, l37, lv2 {
    public final /* synthetic */ q37 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ v27(q37 q37Var, int i, int i2) {
        this.a = q37Var;
        this.b = i;
        this.c = i2;
    }

    @Override // lv2
    public final void accept(Object obj) {
        q37 q37Var = this.a;
        ((w17) q37Var.a.get()).getClass();
        o37 o37Var = q37Var.n;
        if (o37Var != null) {
            o37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // l37
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        q37 q37Var = this.a;
        ul8Var.r0(list, q37Var.f(u07Var, ul8Var, this.b), q37Var.f(u07Var, ul8Var, this.c));
    }

    @Override // k37
    public final void e(ul8 ul8Var, u07 u07Var) {
        q37 q37Var = this.a;
        ul8Var.P(q37Var.f(u07Var, ul8Var, this.b), q37Var.f(u07Var, ul8Var, this.c));
    }
}
