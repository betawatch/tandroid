// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class u27 implements j37, k37, kv2 {
    public final /* synthetic */ p37 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ u27(p37 p37Var, int i, int i2) {
        this.a = p37Var;
        this.b = i;
        this.c = i2;
    }

    @Override // kv2
    public final void accept(Object obj) {
        p37 p37Var = this.a;
        ((v17) p37Var.a.get()).getClass();
        n37 n37Var = p37Var.n;
        if (n37Var != null) {
            n37Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // k37
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        p37 p37Var = this.a;
        ul8Var.r0(list, p37Var.f(u07Var, ul8Var, this.b), p37Var.f(u07Var, ul8Var, this.c));
    }

    @Override // j37
    public final void e(ul8 ul8Var, u07 u07Var) {
        p37 p37Var = this.a;
        ul8Var.P(p37Var.f(u07Var, ul8Var, this.b), p37Var.f(u07Var, ul8Var, this.c));
    }
}
