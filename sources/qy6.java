// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qy6 extends i07 {
    public final String a;
    public final py6 b;

    public qy6(String str, py6 py6Var) {
        this.a = str;
        this.b = py6Var;
    }

    @Override // i07
    public final void f(int i) {
        py6 py6Var;
        String str = this.a;
        if (str == null || (py6Var = this.b) == null) {
            return;
        }
        py6Var.q(i, str);
    }

    @Override // i07
    public final void i(int i) {
        py6 py6Var;
        String str = this.a;
        if (str == null || (py6Var = this.b) == null) {
            return;
        }
        py6Var.r(i, str);
    }
}
