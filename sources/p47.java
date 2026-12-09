// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class p47 implements e57, f57, uv2 {
    public final /* synthetic */ k57 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ p47(k57 k57Var, int i, int i2) {
        this.a = k57Var;
        this.b = i;
        this.c = i2;
    }

    @Override // uv2
    public final void accept(Object obj) {
        k57 k57Var = this.a;
        ((q37) k57Var.a.get()).getClass();
        i57 i57Var = k57Var.n;
        if (i57Var != null) {
            i57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // f57
    public final void b(po8 po8Var, p27 p27Var, List list) {
        k57 k57Var = this.a;
        po8Var.r0(list, k57Var.f(p27Var, po8Var, this.b), k57Var.f(p27Var, po8Var, this.c));
    }

    @Override // e57
    public final void f(po8 po8Var, p27 p27Var) {
        k57 k57Var = this.a;
        po8Var.P(k57Var.f(p27Var, po8Var, this.b), k57Var.f(p27Var, po8Var, this.c));
    }
}
