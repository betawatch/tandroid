// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class u07 implements j17, k17, tu2 {
    public final /* synthetic */ p17 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ u07(p17 p17Var, int i, int i2) {
        this.a = p17Var;
        this.b = i;
        this.c = i2;
    }

    @Override // tu2
    public final void accept(Object obj) {
        p17 p17Var = this.a;
        ((vz6) p17Var.a.get()).getClass();
        n17 n17Var = p17Var.n;
        if (n17Var != null) {
            n17Var.setFixedSize(this.b, this.c);
        }
    }

    @Override // k17
    public final void b(zi8 zi8Var, uy6 uy6Var, List list) {
        p17 p17Var = this.a;
        zi8Var.r0(list, p17Var.f(uy6Var, zi8Var, this.b), p17Var.f(uy6Var, zi8Var, this.c));
    }

    @Override // j17
    public final void f(zi8 zi8Var, uy6 uy6Var) {
        p17 p17Var = this.a;
        zi8Var.P(p17Var.f(uy6Var, zi8Var, this.b), p17Var.f(uy6Var, zi8Var, this.c));
    }
}
