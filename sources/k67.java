// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class k67 implements z67, a77, ov2 {
    public final /* synthetic */ f77 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ k67(f77 f77Var, int i, int i2) {
        this.a = f77Var;
        this.b = i;
        this.c = i2;
    }

    @Override // a77
    public final void a(sq8 sq8Var, j47 j47Var, List list) {
        f77 f77Var = this.a;
        sq8Var.r0(list, f77Var.f(j47Var, sq8Var, this.b), f77Var.f(j47Var, sq8Var, this.c));
    }

    @Override // ov2
    public final void accept(Object obj) {
        f77 f77Var = this.a;
        ((l57) f77Var.a.get()).getClass();
        d77 d77Var = f77Var.n;
        if (d77Var != null) {
            d77Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // z67
    public final void d(sq8 sq8Var, j47 j47Var) {
        f77 f77Var = this.a;
        sq8Var.P(f77Var.f(j47Var, sq8Var, this.b), f77Var.f(j47Var, sq8Var, this.c));
    }
}
