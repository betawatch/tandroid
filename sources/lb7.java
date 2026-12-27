// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class lb7 implements ac7, bc7, ey2 {
    public final /* synthetic */ gc7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ lb7(gc7 gc7Var, int i, int i2) {
        this.a = gc7Var;
        this.b = i;
        this.c = i2;
    }

    @Override // bc7
    public final void a(kw8 kw8Var, l97 l97Var, List list) {
        gc7 gc7Var = this.a;
        kw8Var.r0(list, gc7Var.f(l97Var, kw8Var, this.b), gc7Var.f(l97Var, kw8Var, this.c));
    }

    @Override // ey2
    public final void accept(Object obj) {
        gc7 gc7Var = this.a;
        ((ma7) gc7Var.a.get()).getClass();
        ec7 ec7Var = gc7Var.n;
        if (ec7Var != null) {
            ec7Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // ac7
    public final void f(kw8 kw8Var, l97 l97Var) {
        gc7 gc7Var = this.a;
        kw8Var.P(gc7Var.f(l97Var, kw8Var, this.b), gc7Var.f(l97Var, kw8Var, this.c));
    }
}
