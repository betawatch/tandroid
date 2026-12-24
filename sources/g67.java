// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class g67 implements w67, x67, cw2 {
    public final /* synthetic */ c77 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ g67(c77 c77Var, int i, int i2) {
        this.a = c77Var;
        this.b = i;
        this.c = i2;
    }

    @Override // cw2
    public final void accept(Object obj) {
        c77 c77Var = this.a;
        ((i57) c77Var.a.get()).getClass();
        a77 a77Var = c77Var.n;
        if (a77Var != null) {
            a77Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // x67
    public final void b(br8 br8Var, g47 g47Var, List list) {
        c77 c77Var = this.a;
        br8Var.r0(list, c77Var.f(g47Var, br8Var, this.b), c77Var.f(g47Var, br8Var, this.c));
    }

    @Override // w67
    public final void g(br8 br8Var, g47 g47Var) {
        c77 c77Var = this.a;
        br8Var.P(c77Var.f(g47Var, br8Var, this.b), c77Var.f(g47Var, br8Var, this.c));
    }
}
