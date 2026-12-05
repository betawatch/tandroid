// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class f37 implements u37, v37, kv2 {
    public final /* synthetic */ a47 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ f37(a47 a47Var, int i, int i2) {
        this.a = a47Var;
        this.b = i;
        this.c = i2;
    }

    @Override // kv2
    public final void accept(Object obj) {
        a47 a47Var = this.a;
        ((g27) a47Var.a.get()).getClass();
        y37 y37Var = a47Var.n;
        if (y37Var != null) {
            y37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // v37
    public final void c(bn8 bn8Var, f17 f17Var, List list) {
        a47 a47Var = this.a;
        bn8Var.r0(list, a47Var.f(f17Var, bn8Var, this.b), a47Var.f(f17Var, bn8Var, this.c));
    }

    @Override // u37
    public final void d(bn8 bn8Var, f17 f17Var) {
        a47 a47Var = this.a;
        bn8Var.P(a47Var.f(f17Var, bn8Var, this.b), a47Var.f(f17Var, bn8Var, this.c));
    }
}
