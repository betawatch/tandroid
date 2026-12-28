// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class c57 implements r57, s57, nv2 {
    public final /* synthetic */ x57 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ c57(x57 x57Var, int i, int i2) {
        this.a = x57Var;
        this.b = i;
        this.c = i2;
    }

    @Override // s57
    public final void a(ap8 ap8Var, c37 c37Var, List list) {
        x57 x57Var = this.a;
        ap8Var.r0(list, x57Var.f(c37Var, ap8Var, this.b), x57Var.f(c37Var, ap8Var, this.c));
    }

    @Override // nv2
    public final void accept(Object obj) {
        x57 x57Var = this.a;
        ((d47) x57Var.a.get()).getClass();
        v57 v57Var = x57Var.n;
        if (v57Var != null) {
            v57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // r57
    public final void d(ap8 ap8Var, c37 c37Var) {
        x57 x57Var = this.a;
        ap8Var.P(x57Var.f(c37Var, ap8Var, this.b), x57Var.f(c37Var, ap8Var, this.c));
    }
}
